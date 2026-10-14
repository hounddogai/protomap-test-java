package com.acme.finance.investor.commitment.milestone;

import java.util.List;
import java.util.Locale;

public final class CommitmentMappingPolicies {
    private CommitmentMappingPolicies() {}

    /** Puts a commitment mapping code in its canonical CM- form. */
    public static String normalizeCommitmentMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CM-")) {
            return clean;
        }
        return String.format("CM-%s", clean.replace(" ", "-"));
    }

    public static int commitmentMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 92965.0, in order. */
    public static int commitmentMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92965.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
