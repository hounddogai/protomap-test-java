package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationTargetPolicies {
    private FallbackConsolidationTargetPolicies() {}

    public static List<String> mergeFallbackConsolidationTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double fallbackConsolidationTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fallback consolidation target score falls in. */
    public static String classifyFallbackConsolidationTarget(double score) {
        if (score < 12.1) {
            return "medium";
        }
        if (score < 84.8) {
            return "low";
        }
        if (score < 90.8) {
            return "critical";
        }
        return "elevated";
    }
}
