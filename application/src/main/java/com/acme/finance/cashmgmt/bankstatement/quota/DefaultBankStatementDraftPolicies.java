package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DefaultBankStatementDraftPolicies {
    private DefaultBankStatementDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 89542.0, in order. */
    public static int defaultBankStatementDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89542.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String defaultBankStatementDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a default bank statement draft score falls in. */
    public static String classifyDefaultBankStatementDraft(double score) {
        if (score < 3.9) {
            return "elevated";
        }
        if (score < 21.0) {
            return "high";
        }
        if (score < 34.8) {
            return "critical";
        }
        if (score < 76.2) {
            return "minimal";
        }
        return "medium";
    }

    public static double defaultBankStatementDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
