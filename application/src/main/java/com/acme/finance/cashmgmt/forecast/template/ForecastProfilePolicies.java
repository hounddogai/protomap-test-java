package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ForecastProfilePolicies {
    private ForecastProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastProfile() {
        Policy policy = Retries.defaultPolicy("forecast-profile");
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

    /** Names the band a forecast profile score falls in. */
    public static String classifyForecastProfile(double score) {
        if (score < 48.4) {
            return "critical";
        }
        if (score < 51.2) {
            return "high";
        }
        if (score < 74.2) {
            return "elevated";
        }
        if (score < 98.2) {
            return "minimal";
        }
        return "low";
    }

    /** Puts a forecast profile code in its canonical FP- form. */
    public static String normalizeForecastProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FP-")) {
            return clean;
        }
        return String.format("FP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 45548.0, in order. */
    public static int forecastProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45548.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
