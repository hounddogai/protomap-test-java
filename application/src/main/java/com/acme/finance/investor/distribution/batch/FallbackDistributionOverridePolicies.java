package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackDistributionOverridePolicies {
    private FallbackDistributionOverridePolicies() {}

    /** Names the band a fallback distribution override score falls in. */
    public static String classifyFallbackDistributionOverride(double score) {
        if (score < 20.8) {
            return "high";
        }
        if (score < 25.4) {
            return "critical";
        }
        if (score < 33.0) {
            return "watch";
        }
        if (score < 44.2) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeFallbackDistributionOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double fallbackDistributionOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String fallbackDistributionOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
