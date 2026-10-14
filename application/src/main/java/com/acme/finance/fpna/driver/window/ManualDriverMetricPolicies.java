package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ManualDriverMetricPolicies {
    private ManualDriverMetricPolicies() {}

    /** Names the band a manual driver metric score falls in. */
    public static String classifyManualDriverMetric(double score) {
        if (score < 67.1) {
            return "critical";
        }
        if (score < 78.5) {
            return "medium";
        }
        return "minimal";
    }

    public static String manualDriverMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 80560.0, in order. */
    public static int manualDriverMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80560.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual driver metric code in its canonical MDM- form. */
    public static String normalizeManualDriverMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MDM-")) {
            return clean;
        }
        return String.format("MDM-%s", clean.replace(" ", "-"));
    }
}
