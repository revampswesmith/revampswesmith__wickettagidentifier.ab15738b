import org.apache.wicket.markup.parser.filter.WicketTagIdentifierNew;
import org.apache.wicket.markup.parser.filter.WicketTagIdentifierOrig;
import org.apache.wicket.markup.parser.filter.Set;
import org.apache.wicket.markup.parser.filter.List;
import org.apache.wicket.markup.ComponentTag;
import org.sosy_lab.sv_benchmarks.Verifier;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        testIsWellKnown();
    }


    public static void testInit() {
        WicketTagIdentifierOrig.init();
        Set<String> v0 = WicketTagIdentifierNew.wellKnownTagNamesSet;
        boolean b = cex_harness();
        Verifier.assume(b);
        WicketTagIdentifierNew.wellKnownTagNamesSet = v0;
        WicketTagIdentifierNew.init();
        assert(check());
    }

    public static boolean cex_harness() {
        nondetWicketTagIdentifierNew(2);
        return check();
    }

    public static void testRegisterWellKnownTagName() {
        nondetWicketTagIdentifierOrig(1);
        nondetWicketTagIdentifierNew(1);
        Verifier.assume(check());
        String v0 = nondetString(1);
        WicketTagIdentifierOrig.registerWellKnownTagName(v0);
        Set<String> v1 = WicketTagIdentifierNew.wellKnownTagNamesSet;
        boolean b = cex_harness();
        Verifier.assume(b);
        WicketTagIdentifierNew.wellKnownTagNamesSet = v1;
        WicketTagIdentifierNew.registerWellKnownTagName(v0);
        assert(check());
    }

    public static ComponentTag nondetComponentTag(int depth) {
        return new ComponentTag(nondetString(depth));
    }

    public static void testIsWellKnown() {
        nondetWicketTagIdentifierOrig(1);
        nondetWicketTagIdentifierNew(1);
        Verifier.assume(check());
        ComponentTag v0 = nondetComponentTag(1);
        boolean r1 = WicketTagIdentifierOrig.isWellKnown(v0);
        Set<String> v1 = WicketTagIdentifierNew.wellKnownTagNamesSet;
        boolean b = cex_harness();
        Verifier.assume(b);
        WicketTagIdentifierNew.wellKnownTagNamesSet = v1;
        boolean r2 = WicketTagIdentifierNew.isWellKnown(v0);
        assert(r1 == r2 && check());
    }

    public static void nondetWicketTagIdentifierOrig(int depth) {
        if (Verifier.nondetBoolean())
            WicketTagIdentifierOrig.init();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(depth);
                WicketTagIdentifierOrig.registerWellKnownTagName(v0);
            }
            i++;
        }
    }

    public static void nondetWicketTagIdentifierNew(int depth) {
        Set<String> v0 = Verifier.nondetBoolean() ? null : nondetSet_String(depth);
        WicketTagIdentifierNew.REVAMP_init(v0);
    }

    public static Set<String> nondetSet_String(int depth) {
        Set<String> r = new Set<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(depth);
                r.add(v0);
            }
            i++;
        }
        return r;
    }

    public static String nondetString(int depth) {
        int i = Verifier.nondetInt();
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3) {
            return "d";
        } else if (i == 4) {
            return "A";
        } else if (i == 5) {
            return "B";
        } else if (i == 6) {
            return "C";
        } else  {
            return "D";
        }
    }


    public static boolean check() {
        if (WicketTagIdentifierOrig.wellKnownTagNames == null)
            return WicketTagIdentifierNew.wellKnownTagNamesSet == null;
        if (WicketTagIdentifierNew.wellKnownTagNamesSet == null) return false;
        Set<String> contains = new Set<>();
        for (String s : WicketTagIdentifierOrig.wellKnownTagNames) {
            if (!WicketTagIdentifierNew.wellKnownTagNamesSet.contains(s.toLowerCase(Locale.ENGLISH)))
                return false;
            contains.add(s.toLowerCase(Locale.ENGLISH));
        }
        return contains.equals(WicketTagIdentifierNew.wellKnownTagNamesSet);
    }
}