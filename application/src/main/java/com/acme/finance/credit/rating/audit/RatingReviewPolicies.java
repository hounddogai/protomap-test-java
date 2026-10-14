package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class RatingReviewPolicies {
    private RatingReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRatingReview() {
        Policy policy = Retries.defaultPolicy("rating-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int ratingReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a rating review code in its canonical RR- form. */
    public static String normalizeRatingReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RR-")) {
            return clean;
        }
        return String.format("RR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 50186.0, in order. */
    public static int ratingReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50186.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
