package com.acme.finance.regreport.validation.quota;

import java.util.List;
import java.util.Locale;

public final class ValidationQuotaPolicies {
    private ValidationQuotaPolicies() {}

    /** Puts a validation quota code in its canonical VQ- form. */
    public static String normalizeValidationQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VQ-")) {
            return clean;
        }
        return String.format("VQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 93899.0, in order. */
    public static int validationQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93899.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a validation quota score falls in. */
    public static String classifyValidationQuota(double score) {
        if (score < 52.0) {
            return "high";
        }
        if (score < 83.1) {
            return "ok";
        }
        if (score < 97.5) {
            return "medium";
        }
        return "critical";
    }
}
