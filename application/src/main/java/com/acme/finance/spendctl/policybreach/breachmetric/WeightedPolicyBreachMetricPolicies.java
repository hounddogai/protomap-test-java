package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachMetricPolicies {
    private WeightedPolicyBreachMetricPolicies() {}

    /** Names the band a weighted policy breach metric score falls in. */
    public static String classifyWeightedPolicyBreachMetric(double score) {
        if (score < 15.1) {
            return "watch";
        }
        if (score < 56.5) {
            return "elevated";
        }
        if (score < 68.2) {
            return "high";
        }
        if (score < 97.1) {
            return "medium";
        }
        return "low";
    }

    public static List<String> mergeWeightedPolicyBreachMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 11681.0, in order. */
    public static int weightedPolicyBreachMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11681.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
