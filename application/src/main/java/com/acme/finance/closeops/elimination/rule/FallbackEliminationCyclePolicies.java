package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationCyclePolicies {
    private FallbackEliminationCyclePolicies() {}

    /** Names the band a fallback elimination cycle score falls in. */
    public static String classifyFallbackEliminationCycle(double score) {
        if (score < 15.8) {
            return "low";
        }
        if (score < 78.6) {
            return "ok";
        }
        return "minimal";
    }

    public static List<String> mergeFallbackEliminationCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
