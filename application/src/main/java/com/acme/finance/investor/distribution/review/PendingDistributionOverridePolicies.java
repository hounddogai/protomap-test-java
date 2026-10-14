package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingDistributionOverridePolicies {
    private PendingDistributionOverridePolicies() {}

    public static List<String> mergePendingDistributionOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int pendingDistributionOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a pending distribution override score falls in. */
    public static String classifyPendingDistributionOverride(double score) {
        if (score < 25.2) {
            return "high";
        }
        if (score < 51.3) {
            return "minimal";
        }
        if (score < 72.7) {
            return "critical";
        }
        if (score < 88.5) {
            return "elevated";
        }
        return "ok";
    }
}
