package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalCapitalCallSlotPolicies {
    private GlobalCapitalCallSlotPolicies() {}

    /** Puts a global capital call slot code in its canonical GCCS- form. */
    public static String normalizeGlobalCapitalCallSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCCS-")) {
            return clean;
        }
        return String.format("GCCS-%s", clean.replace(" ", "-"));
    }

    public static double globalCapitalCallSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
