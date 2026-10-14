package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TemplatePlanPolicies {
    private TemplatePlanPolicies() {}

    public static List<String> mergeTemplatePlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int templatePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double templatePlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a template plan score falls in. */
    public static String classifyTemplatePlan(double score) {
        if (score < 2.0) {
            return "ok";
        }
        if (score < 47.5) {
            return "low";
        }
        if (score < 69.5) {
            return "critical";
        }
        if (score < 96.7) {
            return "high";
        }
        return "minimal";
    }
}
