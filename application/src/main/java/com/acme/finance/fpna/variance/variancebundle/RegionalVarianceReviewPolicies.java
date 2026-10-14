package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class RegionalVarianceReviewPolicies {
    private RegionalVarianceReviewPolicies() {}

    public static int regionalVarianceReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 79060.0, in order. */
    public static int regionalVarianceReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79060.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalVarianceReview() {
        Policy policy = Retries.defaultPolicy("regional-variance-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a regional variance review code in its canonical RVR- form. */
    public static String normalizeRegionalVarianceReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVR-")) {
            return clean;
        }
        return String.format("RVR-%s", clean.replace(" ", "-"));
    }
}
