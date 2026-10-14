package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PrimaryCommitmentRulePolicies {
    private PrimaryCommitmentRulePolicies() {}

    public static double primaryCommitmentRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String primaryCommitmentRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a primary commitment rule code in its canonical PCR- form. */
    public static String normalizePrimaryCommitmentRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCR-")) {
            return clean;
        }
        return String.format("PCR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 56261.0, in order. */
    public static int primaryCommitmentRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56261.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
