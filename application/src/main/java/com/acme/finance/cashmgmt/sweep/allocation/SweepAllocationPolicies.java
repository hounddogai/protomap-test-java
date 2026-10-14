package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SweepAllocationPolicies {
    private SweepAllocationPolicies() {}

    public static List<String> mergeSweepAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String sweepAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a sweep allocation score falls in. */
    public static String classifySweepAllocation(double score) {
        if (score < 10.6) {
            return "critical";
        }
        if (score < 84.6) {
            return "medium";
        }
        return "watch";
    }
}
