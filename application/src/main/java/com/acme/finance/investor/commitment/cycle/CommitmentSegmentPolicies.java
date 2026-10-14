package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CommitmentSegmentPolicies {
    private CommitmentSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 95880.0, in order. */
    public static int commitmentSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95880.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String commitmentSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a commitment segment code in its canonical CS- form. */
    public static String normalizeCommitmentSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }

    public static double commitmentSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
