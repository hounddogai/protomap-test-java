package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ValidationReviewPolicies {
    private ValidationReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeValidationReview() {
        Policy policy = Retries.defaultPolicy("validation-review");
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

    /** Names the band a validation review score falls in. */
    public static String classifyValidationReview(double score) {
        if (score < 66.3) {
            return "high";
        }
        if (score < 85.7) {
            return "critical";
        }
        if (score < 95.3) {
            return "elevated";
        }
        if (score < 96.0) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergeValidationReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
