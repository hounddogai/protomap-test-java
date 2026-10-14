package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PoolAllocationPolicies {
    private PoolAllocationPolicies() {}

    public static List<String> mergePoolAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double poolAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pool allocation score falls in. */
    public static String classifyPoolAllocation(double score) {
        if (score < 33.8) {
            return "ok";
        }
        if (score < 42.8) {
            return "watch";
        }
        return "minimal";
    }
}
