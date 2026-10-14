package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SpendLimitReviewPolicies {
    private SpendLimitReviewPolicies() {}

    public static double spendLimitReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a spend limit review code in its canonical SLR- form. */
    public static String normalizeSpendLimitReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLR-")) {
            return clean;
        }
        return String.format("SLR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a spend limit review score falls in. */
    public static String classifySpendLimitReview(double score) {
        if (score < 25.8) {
            return "medium";
        }
        if (score < 35.0) {
            return "elevated";
        }
        if (score < 40.7) {
            return "low";
        }
        if (score < 64.7) {
            return "high";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitReview() {
        Policy policy = Retries.defaultPolicy("spend-limit-review");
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
}
