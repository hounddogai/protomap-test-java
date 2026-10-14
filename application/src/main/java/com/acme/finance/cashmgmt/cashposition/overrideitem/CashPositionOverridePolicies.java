package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CashPositionOverridePolicies {
    private CashPositionOverridePolicies() {}

    /** Puts a cash position override code in its canonical CPO- form. */
    public static String normalizeCashPositionOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPO-")) {
            return clean;
        }
        return String.format("CPO-%s", clean.replace(" ", "-"));
    }

    public static int cashPositionOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static double cashPositionOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
