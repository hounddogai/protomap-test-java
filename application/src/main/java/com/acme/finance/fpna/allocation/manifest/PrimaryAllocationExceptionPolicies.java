package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationExceptionPolicies {
    private PrimaryAllocationExceptionPolicies() {}

    public static List<String> mergePrimaryAllocationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary allocation exception score falls in. */
    public static String classifyPrimaryAllocationException(double score) {
        if (score < 33.5) {
            return "high";
        }
        if (score < 45.8) {
            return "medium";
        }
        if (score < 73.9) {
            return "minimal";
        }
        if (score < 78.3) {
            return "watch";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryAllocationException() {
        Policy policy = Retries.defaultPolicy("primary-allocation-exception");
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

    public static double primaryAllocationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
