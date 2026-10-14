package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SweepPlanPolicies {
    private SweepPlanPolicies() {}

    public static double sweepPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a sweep plan score falls in. */
    public static String classifySweepPlan(double score) {
        if (score < 6.4) {
            return "high";
        }
        if (score < 22.0) {
            return "watch";
        }
        if (score < 59.1) {
            return "low";
        }
        if (score < 94.9) {
            return "ok";
        }
        return "medium";
    }

    public static List<String> mergeSweepPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
