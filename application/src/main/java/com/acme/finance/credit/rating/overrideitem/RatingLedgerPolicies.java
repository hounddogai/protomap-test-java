package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RatingLedgerPolicies {
    private RatingLedgerPolicies() {}

    public static double ratingLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a rating ledger code in its canonical RL- form. */
    public static String normalizeRatingLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RL-")) {
            return clean;
        }
        return String.format("RL-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 10582.0, in order. */
    public static int ratingLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10582.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
