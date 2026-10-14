package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictEliminationExceptionPolicies {
    private StrictEliminationExceptionPolicies() {}

    public static List<String> mergeStrictEliminationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a strict elimination exception score falls in. */
    public static String classifyStrictEliminationException(double score) {
        if (score < 30.4) {
            return "watch";
        }
        if (score < 98.6) {
            return "elevated";
        }
        return "medium";
    }
}
