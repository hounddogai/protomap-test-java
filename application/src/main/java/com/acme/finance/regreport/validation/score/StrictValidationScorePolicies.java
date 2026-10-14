package com.acme.finance.regreport.validation.score;

import java.util.List;
import java.util.Locale;

public final class StrictValidationScorePolicies {
    private StrictValidationScorePolicies() {}

    /** Puts a strict validation score code in its canonical SVS- form. */
    public static String normalizeStrictValidationScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVS-")) {
            return clean;
        }
        return String.format("SVS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 45501.0, in order. */
    public static int strictValidationScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45501.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict validation score score falls in. */
    public static String classifyStrictValidationScore(double score) {
        if (score < 44.4) {
            return "medium";
        }
        if (score < 70.6) {
            return "critical";
        }
        return "minimal";
    }
}
