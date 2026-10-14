package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationEstimatePolicies {
    private AllocationEstimatePolicies() {}

    public static double allocationEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAllocationEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a allocation estimate score falls in. */
    public static String classifyAllocationEstimate(double score) {
        if (score < 3.3) {
            return "watch";
        }
        if (score < 22.7) {
            return "minimal";
        }
        if (score < 27.0) {
            return "elevated";
        }
        if (score < 43.3) {
            return "low";
        }
        return "medium";
    }
}
