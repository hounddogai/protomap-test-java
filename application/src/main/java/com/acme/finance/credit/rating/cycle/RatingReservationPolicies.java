package com.acme.finance.credit.rating.cycle;

import java.util.List;
import java.util.Locale;

public final class RatingReservationPolicies {
    private RatingReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 3979.0, in order. */
    public static int ratingReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3979.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a rating reservation code in its canonical RR- form. */
    public static String normalizeRatingReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RR-")) {
            return clean;
        }
        return String.format("RR-%s", clean.replace(" ", "-"));
    }
}
