package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictCovenantPlanPolicies {
    private StrictCovenantPlanPolicies() {}

    public static int strictCovenantPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double strictCovenantPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeStrictCovenantPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a strict covenant plan score falls in. */
    public static String classifyStrictCovenantPlan(double score) {
        if (score < 5.7) {
            return "ok";
        }
        if (score < 25.2) {
            return "elevated";
        }
        if (score < 94.2) {
            return "low";
        }
        return "minimal";
    }
}
