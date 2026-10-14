package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictValidationBudgetPolicies {
    private StrictValidationBudgetPolicies() {}

    /** Names the band a strict validation budget score falls in. */
    public static String classifyStrictValidationBudget(double score) {
        if (score < 57.1) {
            return "minimal";
        }
        if (score < 62.2) {
            return "high";
        }
        if (score < 64.7) {
            return "critical";
        }
        if (score < 92.7) {
            return "ok";
        }
        return "watch";
    }

    public static List<String> mergeStrictValidationBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
