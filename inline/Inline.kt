package inline

inline fun inlineAction(block: () -> Unit) {
    println("Before")
    block()
    println("After")
}

fun main() {
    inlineAction { println("Executing lambda") }
}

// Decompiled code

//@Metadata(
//    mv = {2, 1, 0},
//    k = 2,
//    xi = 48,
//    d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086\bø\u0001\u0000\u001a\u0006\u0010\u0004\u001a\u00020\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0005"},
//    d2 = {"inline.inlineAction", "", "block", "Lkotlin/Function0;", "inline.main", "Sources of PlayGround"}
//)
//@SourceDebugExtension({"SMAP\nInline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Inline.kt\nInlineKt\n*L\n1#1,9:1\n2#1,4:10\n*S KotlinDebug\n*F\n+ 1 Inline.kt\nInlineKt\n*L\n8#1:10,4\n*E\n"})
//public final class InlineKt {
//    public static final void inline.inlineAction(@NotNull Function0 block) {
//        Intrinsics.checkNotNullParameter(block, "block");
//        int $i$f$inline.inlineAction = 0;
//        System.out.println("Before");
//        block.invoke();
//        System.out.println("After");
//    }
//
//    public static final void inline.main() {
//        int $i$f$inline.inlineAction = 0;
//        System.out.println("Before");
//        int var1 = 0;
//        System.out.println("Executing lambda");       // inline 되었다.
//        System.out.println("After");
//    }
//
//    // $FF: synthetic method
//    public static void inline.main(String[] args) {
//        inline.main();
//    }
//}
