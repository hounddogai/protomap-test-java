package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationOverridePolicies {
    private AllocationOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationOverride() {
        Policy policy = Retries.defaultPolicy("allocation-override");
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

    public static String allocationOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeAllocationOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a allocation override score falls in. */
    public static String classifyAllocationOverride(double score) {
        if (score < 38.9) {
            return "elevated";
        }
        if (score < 64.0) {
            return "critical";
        }
        if (score < 88.5) {
            return "medium";
        }
        return "ok";
    }
}
