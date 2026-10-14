package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationBatchPolicies {
    private AllocationBatchPolicies() {}

    public static double allocationBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a allocation batch score falls in. */
    public static String classifyAllocationBatch(double score) {
        if (score < 34.0) {
            return "high";
        }
        if (score < 41.8) {
            return "ok";
        }
        if (score < 46.3) {
            return "medium";
        }
        if (score < 76.2) {
            return "elevated";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationBatch() {
        Policy policy = Retries.defaultPolicy("allocation-batch");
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

    public static List<String> mergeAllocationBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
