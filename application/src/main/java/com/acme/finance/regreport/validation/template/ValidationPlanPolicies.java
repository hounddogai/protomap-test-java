package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ValidationPlanPolicies {
    private ValidationPlanPolicies() {}

    /** Puts a validation plan code in its canonical VP- form. */
    public static String normalizeValidationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VP-")) {
            return clean;
        }
        return String.format("VP-%s", clean.replace(" ", "-"));
    }

    public static String validationPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a validation plan score falls in. */
    public static String classifyValidationPlan(double score) {
        if (score < 49.0) {
            return "low";
        }
        if (score < 89.5) {
            return "ok";
        }
        if (score < 89.9) {
            return "medium";
        }
        if (score < 93.8) {
            return "high";
        }
        return "minimal";
    }
}
