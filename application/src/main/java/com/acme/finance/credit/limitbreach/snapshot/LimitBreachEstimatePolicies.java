package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachEstimatePolicies {
    private LimitBreachEstimatePolicies() {}

    public static List<String> mergeLimitBreachEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double limitBreachEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a limit breach estimate score falls in. */
    public static String classifyLimitBreachEstimate(double score) {
        if (score < 32.4) {
            return "critical";
        }
        if (score < 64.1) {
            return "high";
        }
        return "minimal";
    }

    public static int limitBreachEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
