package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalSweepSegmentPolicies {
    private RegionalSweepSegmentPolicies() {}

    public static String regionalSweepSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a regional sweep segment score falls in. */
    public static String classifyRegionalSweepSegment(double score) {
        if (score < 14.1) {
            return "elevated";
        }
        if (score < 33.5) {
            return "minimal";
        }
        if (score < 59.8) {
            return "medium";
        }
        return "low";
    }

    public static double regionalSweepSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRegionalSweepSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
