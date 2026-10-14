package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;
import java.util.Locale;

public final class RightOfUseTargetPolicies {
    private RightOfUseTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 15878.0, in order. */
    public static int rightOfUseTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15878.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a right of use target code in its canonical ROUT- form. */
    public static String normalizeRightOfUseTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUT-")) {
            return clean;
        }
        return String.format("ROUT-%s", clean.replace(" ", "-"));
    }

    public static int rightOfUseTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a right of use target score falls in. */
    public static String classifyRightOfUseTarget(double score) {
        if (score < 27.1) {
            return "low";
        }
        if (score < 59.3) {
            return "minimal";
        }
        if (score < 71.7) {
            return "elevated";
        }
        if (score < 98.2) {
            return "high";
        }
        return "critical";
    }
}
