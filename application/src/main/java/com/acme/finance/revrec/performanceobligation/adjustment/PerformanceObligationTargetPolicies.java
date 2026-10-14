package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationTargetPolicies {
    private PerformanceObligationTargetPolicies() {}

    /** Names the band a performance obligation target score falls in. */
    public static String classifyPerformanceObligationTarget(double score) {
        if (score < 30.0) {
            return "elevated";
        }
        if (score < 38.4) {
            return "low";
        }
        if (score < 46.8) {
            return "critical";
        }
        if (score < 84.6) {
            return "ok";
        }
        return "minimal";
    }

    public static List<String> mergePerformanceObligationTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int performanceObligationTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
