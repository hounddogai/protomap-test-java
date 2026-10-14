package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class RatingTierPolicies {
    private RatingTierPolicies() {}

    /** Counts how many amounts fit in a budget of 11732.0, in order. */
    public static int ratingTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11732.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRatingTier() {
        Policy policy = Retries.defaultPolicy("rating-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a rating tier code in its canonical RT- form. */
    public static String normalizeRatingTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RT-")) {
            return clean;
        }
        return String.format("RT-%s", clean.replace(" ", "-"));
    }
}
