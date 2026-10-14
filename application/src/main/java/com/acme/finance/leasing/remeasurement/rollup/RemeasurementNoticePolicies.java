package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementNoticePolicies {
    private RemeasurementNoticePolicies() {}

    public static List<String> mergeRemeasurementNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a remeasurement notice score falls in. */
    public static String classifyRemeasurementNotice(double score) {
        if (score < 8.7) {
            return "low";
        }
        if (score < 29.6) {
            return "watch";
        }
        if (score < 89.7) {
            return "critical";
        }
        if (score < 97.0) {
            return "high";
        }
        return "ok";
    }
}
