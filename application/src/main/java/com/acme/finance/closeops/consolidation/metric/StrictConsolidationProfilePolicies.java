package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictConsolidationProfilePolicies {
    private StrictConsolidationProfilePolicies() {}

    public static double strictConsolidationProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int strictConsolidationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a strict consolidation profile score falls in. */
    public static String classifyStrictConsolidationProfile(double score) {
        if (score < 59.2) {
            return "elevated";
        }
        if (score < 72.8) {
            return "low";
        }
        if (score < 84.6) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergeStrictConsolidationProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
