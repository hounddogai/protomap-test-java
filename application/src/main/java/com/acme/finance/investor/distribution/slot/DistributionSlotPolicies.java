package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionSlotPolicies {
    private DistributionSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionSlot() {
        Policy policy = Retries.defaultPolicy("distribution-slot");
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

    public static List<String> mergeDistributionSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double distributionSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a distribution slot score falls in. */
    public static String classifyDistributionSlot(double score) {
        if (score < 7.9) {
            return "high";
        }
        if (score < 96.5) {
            return "critical";
        }
        if (score < 98.6) {
            return "low";
        }
        return "medium";
    }
}
