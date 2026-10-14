package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictEliminationTargetPolicies {
    private StrictEliminationTargetPolicies() {}

    public static double strictEliminationTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict elimination target code in its canonical SET- form. */
    public static String normalizeStrictEliminationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SET-")) {
            return clean;
        }
        return String.format("SET-%s", clean.replace(" ", "-"));
    }
}
