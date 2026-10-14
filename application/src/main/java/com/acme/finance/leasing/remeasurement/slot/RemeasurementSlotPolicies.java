package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSlotPolicies {
    private RemeasurementSlotPolicies() {}

    public static String remeasurementSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int remeasurementSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a remeasurement slot score falls in. */
    public static String classifyRemeasurementSlot(double score) {
        if (score < 31.0) {
            return "high";
        }
        if (score < 68.1) {
            return "elevated";
        }
        if (score < 84.3) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeRemeasurementSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
