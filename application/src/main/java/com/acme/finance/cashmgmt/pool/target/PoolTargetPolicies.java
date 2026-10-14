package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PoolTargetPolicies {
    private PoolTargetPolicies() {}

    /** Names the band a pool target score falls in. */
    public static String classifyPoolTarget(double score) {
        if (score < 8.2) {
            return "elevated";
        }
        if (score < 91.0) {
            return "watch";
        }
        return "ok";
    }

    public static double poolTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergePoolTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
