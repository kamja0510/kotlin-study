package inline

import kotlin.system.measureNanoTime

inline fun inlineRepeat(times: Int, block: (Int) -> Int): Long {
    var sum = 0L
    repeat(times) { index -> sum += block(index) }
    return sum
}

fun nonInlineRepeat(times: Int, block: (Int) -> Int): Long {
    var sum = 0L
    repeat(times) { index -> sum += block(index) }
    return sum
}

// 계산 결과가 사용되지 않아 JIT가 반복문 전체를 제거하는 일을 막는다.
@Volatile
private var blackhole = 0L

private fun benchmark(name: String, action: () -> Long) {
    val elapsed = measureNanoTime {
        blackhole = blackhole xor action()
    }
    println("$name: ${elapsed / 1_000_000.0} ms")
}

fun main() {
    val iterations = 20_000_000

    // JVM JIT 워밍업: 첫 실행 시간은 클래스 로딩과 JIT 컴파일 비용을 포함한다.
    repeat(5) {
        blackhole = blackhole xor inlineRepeat(iterations) { it * 2 }
        blackhole = blackhole xor nonInlineRepeat(iterations) { it * 2 }
    }

    repeat(5) {
        benchmark("non-inline") { nonInlineRepeat(iterations) { it * 2 } }
        benchmark("inline    ") { inlineRepeat(iterations) { it * 2 } }
    }

    println("inline.blackhole: $blackhole")
}

// non-inline: 17.2273 ms
// inline    : 8.0173 ms
// non-inline: 9.2808 ms
// inline    : 6.5458 ms
// non-inline: 9.7749 ms
// inline    : 5.8734 ms
// non-inline: 12.3772 ms
// inline    : 5.3423 ms
// non-inline: 9.7238 ms
// inline    : 4.9615 ms