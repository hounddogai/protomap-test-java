package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDriverWindowPolicies {
    private AdaptiveDriverWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 89469.0, in order. */
    public static int adaptiveDriverWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89469.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive driver window code in its canonical ADW- form. */
    public static String normalizeAdaptiveDriverWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ADW-")) {
            return clean;
        }
        return String.format("ADW-%s", clean.replace(" ", "-"));
    }

    public static String adaptiveDriverWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a adaptive driver window score falls in. */
    public static String classifyAdaptiveDriverWindow(double score) {
        if (score < 6.2) {
            return "elevated";
        }
        if (score < 70.5) {
            return "critical";
        }
        return "medium";
    }
}
