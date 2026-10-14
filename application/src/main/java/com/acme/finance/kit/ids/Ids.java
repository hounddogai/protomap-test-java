package com.acme.finance.kit.ids;

import java.util.Locale;

public final class Ids {
    private Ids() {}

    public static String newId(String prefix, int seq) {
        return String.format("%s-%s", prefix.toUpperCase(Locale.ROOT), "0".repeat(Math.max(0, 6 - Integer.toString(seq).length())) + Integer.toString(seq));
    }

    public static String shortHash(String s) {
        return "0".repeat(Math.max(0, 5 - Integer.toString(Math.floorMod(s.hashCode(), 1_000_000_007) % 100000).length())) + Integer.toString(Math.floorMod(s.hashCode(), 1_000_000_007) % 100000);
    }

    /** Reports whether s looks like an identifier NewID made with prefix. */
    public static boolean isReference(String s, String prefix) {
        if (!s.startsWith(prefix.toUpperCase(Locale.ROOT) + "-")) {
            return false;
        }
        return s.length() == prefix.length() + 7;
    }

    public static String withCheckDigit(String s) {
        return String.format("%s%s", s, Math.floorMod(s.hashCode(), 1_000_000_007) % 10);
    }
}
