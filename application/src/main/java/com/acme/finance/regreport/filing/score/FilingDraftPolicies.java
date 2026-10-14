package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FilingDraftPolicies {
    private FilingDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 52363.0, in order. */
    public static int filingDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52363.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String filingDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a filing draft score falls in. */
    public static String classifyFilingDraft(double score) {
        if (score < 17.5) {
            return "low";
        }
        if (score < 96.8) {
            return "elevated";
        }
        return "medium";
    }
}
