package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BatchedFundPlanPolicies {
    private BatchedFundPlanPolicies() {}

    /** Counts how many amounts fit in a budget of 55281.0, in order. */
    public static int batchedFundPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55281.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a batched fund plan code in its canonical BFP- form. */
    public static String normalizeBatchedFundPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BFP-")) {
            return clean;
        }
        return String.format("BFP-%s", clean.replace(" ", "-"));
    }

    public static int batchedFundPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String batchedFundPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
