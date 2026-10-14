package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ForecastAllocationPolicies {
    private ForecastAllocationPolicies() {}

    /** Names the band a forecast allocation score falls in. */
    public static String classifyForecastAllocation(double score) {
        if (score < 49.7) {
            return "watch";
        }
        if (score < 51.5) {
            return "elevated";
        }
        if (score < 62.0) {
            return "medium";
        }
        if (score < 74.5) {
            return "ok";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastAllocation() {
        Policy policy = Retries.defaultPolicy("forecast-allocation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double forecastAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 76922.0, in order. */
    public static int forecastAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76922.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
