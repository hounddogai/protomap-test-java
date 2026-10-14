package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CovenantBudgetPolicies {
    private CovenantBudgetPolicies() {}

    public static List<String> mergeCovenantBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a covenant budget score falls in. */
    public static String classifyCovenantBudget(double score) {
        if (score < 58.7) {
            return "critical";
        }
        if (score < 62.0) {
            return "minimal";
        }
        return "low";
    }
}
