package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingCyclePolicies {
    private AdaptiveRatingCyclePolicies() {}

    /** Names the band a adaptive rating cycle score falls in. */
    public static String classifyAdaptiveRatingCycle(double score) {
        if (score < 12.2) {
            return "minimal";
        }
        if (score < 38.7) {
            return "ok";
        }
        return "elevated";
    }

    public static List<String> mergeAdaptiveRatingCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
