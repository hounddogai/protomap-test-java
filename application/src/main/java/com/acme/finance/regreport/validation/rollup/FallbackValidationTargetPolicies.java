package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationTargetPolicies {
    private FallbackValidationTargetPolicies() {}

    /** Names the band a fallback validation target score falls in. */
    public static String classifyFallbackValidationTarget(double score) {
        if (score < 34.4) {
            return "critical";
        }
        if (score < 37.0) {
            return "ok";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackValidationTarget() {
        Policy policy = Retries.defaultPolicy("fallback-validation-target");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeFallbackValidationTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String fallbackValidationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
