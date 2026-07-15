package inline

fun standardAction(block: () -> Unit) {
    println("Before")
    block()
    println("After")
}

fun main() {
    standardAction { println("Executing lambda") }
}

// Decompiled code

//@Metadata(
//    mv = {2, 1, 0},
//    k = 2,
//    xi = 48,
//    d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u001a\u0006\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"},
//    d2 = {"inline.standardAction", "", "block", "Lkotlin/Function0;", "inline.main", "Sources of PlayGround"}
//)
//public final class StandardActionExampleKt {
//    public static final void inline.standardAction(@NotNull Function0 block) {
//        Intrinsics.checkNotNullParameter(block, "block");
//        System.out.println("Before");
//        block.invoke();
//        System.out.println("After");
//    }
//
//    public static final void inline.main() {
//        inline.standardAction(StandardActionExampleKt::inline.main$lambda$0);       //  내부적으로 Function0 객체 생성, 컴파일 시 클래스 파일을 늘리지 않기 위한 최적화
//    }
//
//    // $FF: synthetic method
//    public static void inline.main(String[] args) {
//        inline.main();
//    }
//
//    private static final Unit inline.main$lambda$0() {
//        System.out.println("Executing lambda");
//        return Unit.INSTANCE;
//    }
//}