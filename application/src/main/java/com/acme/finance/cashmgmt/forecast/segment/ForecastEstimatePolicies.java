package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ForecastEstimatePolicies {
    private ForecastEstimatePolicies() {}

    /** Names the band a forecast estimate score falls in. */
    public static String classifyForecastEstimate(double score) {
        if (score < 11.7) {
            return "high";
        }
        if (score < 47.6) {
            return "low";
        }
        if (score < 71.1) {
            return "minimal";
        }
        return "ok";
    }

    public static double forecastEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 54032.0, in order. */
    public static int forecastEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54032.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastEstimate() {
        Policy policy = Retries.defaultPolicy("forecast-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
