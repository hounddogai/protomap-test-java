package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementMappingPolicies {
    private RollingRemeasurementMappingPolicies() {}

    /** Names the band a rolling remeasurement mapping score falls in. */
    public static String classifyRollingRemeasurementMapping(double score) {
        if (score < 2.7) {
            return "high";
        }
        if (score < 21.5) {
            return "medium";
        }
        if (score < 38.0) {
            return "watch";
        }
        return "elevated";
    }

    public static List<String> mergeRollingRemeasurementMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 40837.0, in order. */
    public static int rollingRemeasurementMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40837.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rollingRemeasurementMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
