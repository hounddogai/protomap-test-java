package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class DefaultCommitmentForecastPolicies {
    private DefaultCommitmentForecastPolicies() {}

    /** Names the band a default commitment forecast score falls in. */
    public static String classifyDefaultCommitmentForecast(double score) {
        if (score < 40.5) {
            return "high";
        }
        if (score < 41.1) {
            return "ok";
        }
        if (score < 41.2) {
            return "watch";
        }
        if (score < 73.0) {
            return "medium";
        }
        return "critical";
    }

    /** Puts a default commitment forecast code in its canonical DCF- form. */
    public static String normalizeDefaultCommitmentForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCF-")) {
            return clean;
        }
        return String.format("DCF-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 84834.0, in order. */
    public static int defaultCommitmentForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84834.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultCommitmentForecast() {
        Policy policy = Retries.defaultPolicy("default-commitment-forecast");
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
}
