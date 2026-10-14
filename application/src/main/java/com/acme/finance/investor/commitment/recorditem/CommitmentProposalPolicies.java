package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CommitmentProposalPolicies {
    private CommitmentProposalPolicies() {}

    public static String commitmentProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a commitment proposal code in its canonical CP- form. */
    public static String normalizeCommitmentProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }

    public static double commitmentProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 81870.0, in order. */
    public static int commitmentProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81870.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
