package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CovenantDraftPolicies {
    private CovenantDraftPolicies() {}

    /** Names the band a covenant draft score falls in. */
    public static String classifyCovenantDraft(double score) {
        if (score < 56.3) {
            return "elevated";
        }
        if (score < 66.3) {
            return "critical";
        }
        if (score < 74.3) {
            return "high";
        }
        if (score < 97.0) {
            return "watch";
        }
        return "minimal";
    }

    public static List<String> mergeCovenantDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
