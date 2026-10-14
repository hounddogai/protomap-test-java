package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualVarianceBudgetPolicies {
    private ManualVarianceBudgetPolicies() {}

    /** Names the band a manual variance budget score falls in. */
    public static String classifyManualVarianceBudget(double score) {
        if (score < 91.5) {
            return "elevated";
        }
        if (score < 96.9) {
            return "low";
        }
        return "minimal";
    }

    public static List<String> mergeManualVarianceBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
