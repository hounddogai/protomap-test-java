package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CapitalCallLedgerPolicies {
    private CapitalCallLedgerPolicies() {}

    /** Names the band a capital call ledger score falls in. */
    public static String classifyCapitalCallLedger(double score) {
        if (score < 38.3) {
            return "high";
        }
        if (score < 39.0) {
            return "medium";
        }
        return "low";
    }

    /** Puts a capital call ledger code in its canonical CCL- form. */
    public static String normalizeCapitalCallLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCL-")) {
            return clean;
        }
        return String.format("CCL-%s", clean.replace(" ", "-"));
    }

    public static double capitalCallLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int capitalCallLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
