package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LimitBreachRequestPolicies {
    private LimitBreachRequestPolicies() {}

    /** Names the band a limit breach request score falls in. */
    public static String classifyLimitBreachRequest(double score) {
        if (score < 14.2) {
            return "critical";
        }
        if (score < 18.8) {
            return "medium";
        }
        if (score < 54.4) {
            return "ok";
        }
        if (score < 94.7) {
            return "watch";
        }
        return "elevated";
    }

    public static String limitBreachRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a limit breach request code in its canonical LBR- form. */
    public static String normalizeLimitBreachRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBR-")) {
            return clean;
        }
        return String.format("LBR-%s", clean.replace(" ", "-"));
    }

    public static double limitBreachRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
