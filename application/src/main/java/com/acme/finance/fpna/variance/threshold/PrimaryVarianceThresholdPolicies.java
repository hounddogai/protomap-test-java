package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PrimaryVarianceThresholdPolicies {
    private PrimaryVarianceThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryVarianceThreshold() {
        Policy policy = Retries.defaultPolicy("primary-variance-threshold");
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

    /** Names the band a primary variance threshold score falls in. */
    public static String classifyPrimaryVarianceThreshold(double score) {
        if (score < 35.1) {
            return "ok";
        }
        if (score < 68.1) {
            return "low";
        }
        if (score < 79.7) {
            return "critical";
        }
        return "high";
    }

    /** Puts a primary variance threshold code in its canonical PVT- form. */
    public static String normalizePrimaryVarianceThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVT-")) {
            return clean;
        }
        return String.format("PVT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 63352.0, in order. */
    public static int primaryVarianceThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63352.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
