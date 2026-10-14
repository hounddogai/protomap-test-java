package com.acme.finance.fpna.driver.metric;

import java.util.List;
import java.util.Locale;

public final class DriverTargetPolicies {
    private DriverTargetPolicies() {}

    /** Puts a driver target code in its canonical DT- form. */
    public static String normalizeDriverTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DT-")) {
            return clean;
        }
        return String.format("DT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 59191.0, in order. */
    public static int driverTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59191.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a driver target score falls in. */
    public static String classifyDriverTarget(double score) {
        if (score < 22.5) {
            return "low";
        }
        if (score < 26.0) {
            return "critical";
        }
        if (score < 62.9) {
            return "high";
        }
        if (score < 96.2) {
            return "ok";
        }
        return "watch";
    }
}
