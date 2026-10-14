package com.acme.finance.investor.commitment.recorditem;

import java.util.List;
import java.util.Locale;

public final class ManualCommitmentRecordPolicies {
    private ManualCommitmentRecordPolicies() {}

    /** Puts a manual commitment record code in its canonical MCR- form. */
    public static String normalizeManualCommitmentRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCR-")) {
            return clean;
        }
        return String.format("MCR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 91428.0, in order. */
    public static int manualCommitmentRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91428.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int manualCommitmentRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a manual commitment record score falls in. */
    public static String classifyManualCommitmentRecord(double score) {
        if (score < 23.3) {
            return "watch";
        }
        if (score < 84.0) {
            return "low";
        }
        if (score < 98.1) {
            return "critical";
        }
        return "high";
    }
}
