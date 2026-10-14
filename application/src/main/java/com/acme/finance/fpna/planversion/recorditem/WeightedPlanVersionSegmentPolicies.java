package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPlanVersionSegmentPolicies {
    private WeightedPlanVersionSegmentPolicies() {}

    /** Names the band a weighted plan version segment score falls in. */
    public static String classifyWeightedPlanVersionSegment(double score) {
        if (score < 4.5) {
            return "watch";
        }
        if (score < 20.1) {
            return "ok";
        }
        if (score < 92.8) {
            return "low";
        }
        if (score < 97.6) {
            return "medium";
        }
        return "high";
    }

    public static List<String> mergeWeightedPlanVersionSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String weightedPlanVersionSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
