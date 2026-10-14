package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachSummaryPolicies {
    private WeightedPolicyBreachSummaryPolicies() {}

    /** Names the band a weighted policy breach summary score falls in. */
    public static String classifyWeightedPolicyBreachSummary(double score) {
        if (score < 1.3) {
            return "elevated";
        }
        if (score < 38.4) {
            return "medium";
        }
        if (score < 61.6) {
            return "minimal";
        }
        if (score < 71.0) {
            return "critical";
        }
        return "watch";
    }

    public static List<String> mergeWeightedPolicyBreachSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int weightedPolicyBreachSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
