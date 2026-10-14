package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationCyclePolicies {
    private FallbackReconciliationCyclePolicies() {}

    /** Names the band a fallback reconciliation cycle score falls in. */
    public static String classifyFallbackReconciliationCycle(double score) {
        if (score < 10.5) {
            return "elevated";
        }
        if (score < 12.0) {
            return "high";
        }
        if (score < 73.4) {
            return "watch";
        }
        return "medium";
    }

    public static List<String> mergeFallbackReconciliationCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackReconciliationCycle() {
        Policy policy = Retries.defaultPolicy("fallback-reconciliation-cycle");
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

    public static double fallbackReconciliationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
