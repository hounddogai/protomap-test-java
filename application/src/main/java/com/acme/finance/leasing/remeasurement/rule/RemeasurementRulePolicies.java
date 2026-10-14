package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementRulePolicies {
    private RemeasurementRulePolicies() {}

    public static List<String> mergeRemeasurementRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 81406.0, in order. */
    public static int remeasurementRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81406.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a remeasurement rule score falls in. */
    public static String classifyRemeasurementRule(double score) {
        if (score < 4.9) {
            return "critical";
        }
        if (score < 13.1) {
            return "minimal";
        }
        if (score < 95.2) {
            return "watch";
        }
        return "ok";
    }

    public static int remeasurementRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
