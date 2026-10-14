package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CollateralBatchPolicies {
    private CollateralBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 35622.0, in order. */
    public static int collateralBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35622.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String collateralBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a collateral batch score falls in. */
    public static String classifyCollateralBatch(double score) {
        if (score < 18.8) {
            return "medium";
        }
        if (score < 36.2) {
            return "ok";
        }
        return "minimal";
    }
}
