package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachMappingPolicies {
    private WeightedPolicyBreachMappingPolicies() {}

    /** Names the band a weighted policy breach mapping score falls in. */
    public static String classifyWeightedPolicyBreachMapping(double score) {
        if (score < 40.7) {
            return "watch";
        }
        if (score < 41.0) {
            return "high";
        }
        if (score < 49.9) {
            return "ok";
        }
        return "medium";
    }

    public static double weightedPolicyBreachMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeWeightedPolicyBreachMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
