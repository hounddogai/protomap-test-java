package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;
import java.util.Locale;

public final class ForecastReviewPolicies {
    private ForecastReviewPolicies() {}

    /** Names the band a forecast review score falls in. */
    public static String classifyForecastReview(double score) {
        if (score < 22.0) {
            return "low";
        }
        if (score < 34.0) {
            return "ok";
        }
        if (score < 45.9) {
            return "minimal";
        }
        if (score < 93.5) {
            return "medium";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 24611.0, in order. */
    public static int forecastReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24611.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a forecast review code in its canonical FR- form. */
    public static String normalizeForecastReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }
}
