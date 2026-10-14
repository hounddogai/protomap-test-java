package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackVarianceDraftPolicies {
    private FallbackVarianceDraftPolicies() {}

    /** Names the band a fallback variance draft score falls in. */
    public static String classifyFallbackVarianceDraft(double score) {
        if (score < 7.1) {
            return "watch";
        }
        if (score < 53.3) {
            return "elevated";
        }
        if (score < 56.4) {
            return "minimal";
        }
        if (score < 95.1) {
            return "ok";
        }
        return "critical";
    }

    public static String fallbackVarianceDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeFallbackVarianceDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
