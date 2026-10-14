package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class DriverThresholdPolicies {
    private DriverThresholdPolicies() {}

    public static String driverThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a driver threshold code in its canonical DT- form. */
    public static String normalizeDriverThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DT-")) {
            return clean;
        }
        return String.format("DT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a driver threshold score falls in. */
    public static String classifyDriverThreshold(double score) {
        if (score < 25.2) {
            return "watch";
        }
        if (score < 41.3) {
            return "elevated";
        }
        if (score < 85.5) {
            return "ok";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 68953.0, in order. */
    public static int driverThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68953.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
