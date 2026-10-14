package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedCollateralBundlePolicies {
    private BatchedCollateralBundlePolicies() {}

    public static int batchedCollateralBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String batchedCollateralBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 89374.0, in order. */
    public static int batchedCollateralBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89374.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched collateral bundle score falls in. */
    public static String classifyBatchedCollateralBundle(double score) {
        if (score < 23.9) {
            return "elevated";
        }
        if (score < 43.5) {
            return "critical";
        }
        if (score < 58.1) {
            return "watch";
        }
        if (score < 100.0) {
            return "high";
        }
        return "minimal";
    }
}
