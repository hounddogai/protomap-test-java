package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledVarianceThresholdPolicies {
    private ScheduledVarianceThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 12463.0, in order. */
    public static int scheduledVarianceThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12463.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a scheduled variance threshold score falls in. */
    public static String classifyScheduledVarianceThreshold(double score) {
        if (score < 64.7) {
            return "watch";
        }
        if (score < 90.4) {
            return "high";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledVarianceThreshold() {
        Policy policy = Retries.defaultPolicy("scheduled-variance-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a scheduled variance threshold code in its canonical SVT- form. */
    public static String normalizeScheduledVarianceThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVT-")) {
            return clean;
        }
        return String.format("SVT-%s", clean.replace(" ", "-"));
    }
}
