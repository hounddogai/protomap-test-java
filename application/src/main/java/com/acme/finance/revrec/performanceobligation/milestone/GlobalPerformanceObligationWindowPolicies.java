package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationWindowPolicies {
    private GlobalPerformanceObligationWindowPolicies() {}

    public static List<String> mergeGlobalPerformanceObligationWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global performance obligation window score falls in. */
    public static String classifyGlobalPerformanceObligationWindow(double score) {
        if (score < 6.1) {
            return "low";
        }
        if (score < 34.1) {
            return "elevated";
        }
        if (score < 83.5) {
            return "medium";
        }
        if (score < 99.6) {
            return "watch";
        }
        return "ok";
    }

    public static int globalPerformanceObligationWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String globalPerformanceObligationWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
