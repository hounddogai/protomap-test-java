package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedContractForecastPolicies {
    private BatchedContractForecastPolicies() {}

    /** Names the band a batched contract forecast score falls in. */
    public static String classifyBatchedContractForecast(double score) {
        if (score < 10.8) {
            return "watch";
        }
        if (score < 19.8) {
            return "elevated";
        }
        if (score < 74.0) {
            return "minimal";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 58441.0, in order. */
    public static int batchedContractForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58441.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String batchedContractForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double batchedContractForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
