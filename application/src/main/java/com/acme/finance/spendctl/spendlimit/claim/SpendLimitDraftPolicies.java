package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SpendLimitDraftPolicies {
    private SpendLimitDraftPolicies() {}

    public static double spendLimitDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a spend limit draft score falls in. */
    public static String classifySpendLimitDraft(double score) {
        if (score < 6.2) {
            return "minimal";
        }
        if (score < 17.3) {
            return "high";
        }
        if (score < 37.7) {
            return "low";
        }
        if (score < 42.5) {
            return "elevated";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitDraft() {
        Policy policy = Retries.defaultPolicy("spend-limit-draft");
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

    public static int spendLimitDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
