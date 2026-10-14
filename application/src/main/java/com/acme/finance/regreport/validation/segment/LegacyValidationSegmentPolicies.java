package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyValidationSegmentPolicies {
    private LegacyValidationSegmentPolicies() {}

    public static List<String> mergeLegacyValidationSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double legacyValidationSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a legacy validation segment score falls in. */
    public static String classifyLegacyValidationSegment(double score) {
        if (score < 15.8) {
            return "critical";
        }
        if (score < 78.6) {
            return "ok";
        }
        if (score < 79.0) {
            return "minimal";
        }
        if (score < 93.2) {
            return "medium";
        }
        return "low";
    }
}
