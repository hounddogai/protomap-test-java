package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedAllocationEntryPolicies {
    private WeightedAllocationEntryPolicies() {}

    public static double weightedAllocationEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted allocation entry score falls in. */
    public static String classifyWeightedAllocationEntry(double score) {
        if (score < 42.0) {
            return "elevated";
        }
        if (score < 64.6) {
            return "critical";
        }
        if (score < 69.0) {
            return "medium";
        }
        if (score < 91.7) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeWeightedAllocationEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
