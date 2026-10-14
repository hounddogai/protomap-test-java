package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RatingDraftPolicies {
    private RatingDraftPolicies() {}

    public static int ratingDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a rating draft score falls in. */
    public static String classifyRatingDraft(double score) {
        if (score < 46.4) {
            return "watch";
        }
        if (score < 91.6) {
            return "elevated";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRatingDraft() {
        Policy policy = Retries.defaultPolicy("rating-draft");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String ratingDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
