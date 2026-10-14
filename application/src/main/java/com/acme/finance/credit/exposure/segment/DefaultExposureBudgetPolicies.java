package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultExposureBudgetPolicies {
    private DefaultExposureBudgetPolicies() {}

    public static List<String> mergeDefaultExposureBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a default exposure budget score falls in. */
    public static String classifyDefaultExposureBudget(double score) {
        if (score < 1.8) {
            return "elevated";
        }
        if (score < 80.3) {
            return "medium";
        }
        if (score < 98.5) {
            return "ok";
        }
        return "low";
    }
}
