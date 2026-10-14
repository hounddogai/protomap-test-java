package com.acme.finance.credit.creditline.score;

import java.util.List;
import java.util.Locale;

public final class LegacyCreditLineAssignmentPolicies {
    private LegacyCreditLineAssignmentPolicies() {}

    public static int legacyCreditLineAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 26371.0, in order. */
    public static int legacyCreditLineAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26371.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a legacy credit line assignment code in its canonical LCLA- form. */
    public static String normalizeLegacyCreditLineAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCLA-")) {
            return clean;
        }
        return String.format("LCLA-%s", clean.replace(" ", "-"));
    }
}
