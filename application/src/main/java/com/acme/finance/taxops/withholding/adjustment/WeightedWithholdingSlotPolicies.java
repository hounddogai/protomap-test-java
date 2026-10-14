package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedWithholdingSlotPolicies {
    private WeightedWithholdingSlotPolicies() {}

    public static List<String> mergeWeightedWithholdingSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a weighted withholding slot score falls in. */
    public static String classifyWeightedWithholdingSlot(double score) {
        if (score < 23.2) {
            return "low";
        }
        if (score < 30.5) {
            return "elevated";
        }
        if (score < 32.3) {
            return "critical";
        }
        return "high";
    }

    public static String weightedWithholdingSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int weightedWithholdingSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
