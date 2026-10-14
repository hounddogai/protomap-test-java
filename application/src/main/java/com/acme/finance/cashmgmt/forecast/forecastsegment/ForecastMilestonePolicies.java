package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ForecastMilestonePolicies {
    private ForecastMilestonePolicies() {}

    public static int forecastMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a forecast milestone score falls in. */
    public static String classifyForecastMilestone(double score) {
        if (score < 54.1) {
            return "ok";
        }
        if (score < 56.9) {
            return "medium";
        }
        if (score < 87.3) {
            return "elevated";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastMilestone() {
        Policy policy = Retries.defaultPolicy("forecast-milestone");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 5623.0, in order. */
    public static int forecastMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5623.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
