package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryTemplateReviewPolicies {
    private PrimaryTemplateReviewPolicies() {}

    /** Names the band a primary template review score falls in. */
    public static String classifyPrimaryTemplateReview(double score) {
        if (score < 23.6) {
            return "watch";
        }
        if (score < 34.5) {
            return "high";
        }
        if (score < 39.7) {
            return "critical";
        }
        if (score < 52.2) {
            return "ok";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryTemplateReview() {
        Policy policy = Retries.defaultPolicy("primary-template-review");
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

    public static double primaryTemplateReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
