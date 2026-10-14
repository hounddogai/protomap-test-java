package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineBatchPolicies {
    private CreditLineBatchPolicies() {}

    /** Names the band a credit line batch score falls in. */
    public static String classifyCreditLineBatch(double score) {
        if (score < 7.5) {
            return "minimal";
        }
        if (score < 21.6) {
            return "high";
        }
        if (score < 76.3) {
            return "elevated";
        }
        return "watch";
    }

    public static double creditLineBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 28232.0, in order. */
    public static int creditLineBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28232.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String creditLineBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
