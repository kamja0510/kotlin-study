package inline

inline fun <reified T> isInstanceOf(value: Any): Boolean {
    return value is T
}

fun main() {
    val result = isInstanceOf<Int>("hello")
}

// Decompiled code

//@Metadata(
//    mv = {2, 1, 0},
//    k = 2,
//    xi = 48,
//    d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b\u001a\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
//    d2 = {"inline.isInstanceOf", "", "T", "value", "", "inline.main", "", "Sources of PlayGround"}
//)
//@SourceDebugExtension({"SMAP\nReified.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reified.kt\nReifiedKt\n*L\n1#1,38:1\n2#1:39\n*S KotlinDebug\n*F\n+ 1 Reified.kt\nReifiedKt\n*L\n6#1:39\n*E\n"})
//public final class ReifiedKt {
//    // $FF: synthetic method
//    public static final boolean inline.isInstanceOf(Object value) {
//        Intrinsics.checkNotNullParameter(value, "value");
//        int $i$f$inline.isInstanceOf = 0;
//        Intrinsics.reifiedOperationMarker(3, "T");
//        return value instanceof Object;
//    }
//
//    public static final void inline.main() {
//        Object value$iv = "hello";
//        int $i$f$inline.isInstanceOf = 0;
//        boolean result = value$iv instanceof Integer;     // 타입 구체화 지점
//    }
//
//    // $FF: synthetic method
//    public static void inline.main(String[] args) {
//        inline.main();
//    }
//}