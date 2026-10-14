package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledPlanVersionRequestPolicies {
    private ScheduledPlanVersionRequestPolicies() {}

    public static double scheduledPlanVersionRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 91409.0, in order. */
    public static int scheduledPlanVersionRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91409.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int scheduledPlanVersionRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static List<String> mergeScheduledPlanVersionRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
