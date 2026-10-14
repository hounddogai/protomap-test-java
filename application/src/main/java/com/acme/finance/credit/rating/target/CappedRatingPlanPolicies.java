package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedRatingPlanPolicies {
    private CappedRatingPlanPolicies() {}

    /** Names the band a capped rating plan score falls in. */
    public static String classifyCappedRatingPlan(double score) {
        if (score < 6.0) {
            return "elevated";
        }
        if (score < 74.7) {
            return "low";
        }
        if (score < 99.1) {
            return "ok";
        }
        return "critical";
    }

    public static List<String> mergeCappedRatingPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
