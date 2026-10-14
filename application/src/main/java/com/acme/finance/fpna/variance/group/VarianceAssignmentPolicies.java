package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VarianceAssignmentPolicies {
    private VarianceAssignmentPolicies() {}

    public static List<String> mergeVarianceAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double varianceAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceAssignment() {
        Policy policy = Retries.defaultPolicy("variance-assignment");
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

    /** Names the band a variance assignment score falls in. */
    public static String classifyVarianceAssignment(double score) {
        if (score < 45.6) {
            return "high";
        }
        if (score < 72.7) {
            return "ok";
        }
        if (score < 72.8) {
            return "minimal";
        }
        if (score < 99.2) {
            return "elevated";
        }
        return "medium";
    }
}
