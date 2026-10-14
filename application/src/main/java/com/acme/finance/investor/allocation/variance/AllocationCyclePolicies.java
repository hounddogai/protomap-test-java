package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationCyclePolicies {
    private AllocationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationCycle() {
        Policy policy = Retries.defaultPolicy("allocation-cycle");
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

    public static double allocationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a allocation cycle score falls in. */
    public static String classifyAllocationCycle(double score) {
        if (score < 43.6) {
            return "low";
        }
        if (score < 48.2) {
            return "critical";
        }
        return "ok";
    }

    public static List<String> mergeAllocationCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
