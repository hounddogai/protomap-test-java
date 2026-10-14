package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachAssignmentPolicies {
    private WeightedPolicyBreachAssignmentPolicies() {}

    public static double weightedPolicyBreachAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeWeightedPolicyBreachAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a weighted policy breach assignment score falls in. */
    public static String classifyWeightedPolicyBreachAssignment(double score) {
        if (score < 23.4) {
            return "elevated";
        }
        if (score < 31.1) {
            return "minimal";
        }
        if (score < 47.3) {
            return "high";
        }
        if (score < 54.1) {
            return "ok";
        }
        return "medium";
    }
}
