package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnPlanPolicies {
    private StatutoryReturnPlanPolicies() {}

    public static List<String> mergeStatutoryReturnPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a statutory return plan score falls in. */
    public static String classifyStatutoryReturnPlan(double score) {
        if (score < 16.6) {
            return "medium";
        }
        if (score < 70.4) {
            return "low";
        }
        if (score < 87.4) {
            return "minimal";
        }
        if (score < 92.1) {
            return "critical";
        }
        return "elevated";
    }
}
