package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ForecastProposalPolicies {
    private ForecastProposalPolicies() {}

    /** Names the band a forecast proposal score falls in. */
    public static String classifyForecastProposal(double score) {
        if (score < 11.4) {
            return "low";
        }
        if (score < 28.6) {
            return "high";
        }
        if (score < 47.2) {
            return "medium";
        }
        if (score < 72.1) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastProposal() {
        Policy policy = Retries.defaultPolicy("forecast-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String forecastProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double forecastProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
