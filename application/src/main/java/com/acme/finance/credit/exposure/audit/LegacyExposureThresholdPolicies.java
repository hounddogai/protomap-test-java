package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyExposureThresholdPolicies {
    private LegacyExposureThresholdPolicies() {}

    public static List<String> mergeLegacyExposureThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a legacy exposure threshold score falls in. */
    public static String classifyLegacyExposureThreshold(double score) {
        if (score < 55.5) {
            return "minimal";
        }
        if (score < 67.5) {
            return "ok";
        }
        if (score < 89.4) {
            return "elevated";
        }
        if (score < 96.5) {
            return "high";
        }
        return "medium";
    }

    public static double legacyExposureThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String legacyExposureThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
