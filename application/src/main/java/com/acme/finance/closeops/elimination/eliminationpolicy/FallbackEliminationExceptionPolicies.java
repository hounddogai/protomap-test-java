package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationExceptionPolicies {
    private FallbackEliminationExceptionPolicies() {}

    public static List<String> mergeFallbackEliminationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int fallbackEliminationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a fallback elimination exception score falls in. */
    public static String classifyFallbackEliminationException(double score) {
        if (score < 26.6) {
            return "watch";
        }
        if (score < 85.8) {
            return "critical";
        }
        return "high";
    }
}
