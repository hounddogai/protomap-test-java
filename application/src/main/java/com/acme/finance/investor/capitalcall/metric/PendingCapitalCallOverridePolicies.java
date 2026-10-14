package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingCapitalCallOverridePolicies {
    private PendingCapitalCallOverridePolicies() {}

    public static double pendingCapitalCallOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a pending capital call override code in its canonical PCCO- form. */
    public static String normalizePendingCapitalCallOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCCO-")) {
            return clean;
        }
        return String.format("PCCO-%s", clean.replace(" ", "-"));
    }
}
