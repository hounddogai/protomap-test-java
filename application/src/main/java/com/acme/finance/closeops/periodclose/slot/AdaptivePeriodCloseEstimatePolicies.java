package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptivePeriodCloseEstimatePolicies {
    private AdaptivePeriodCloseEstimatePolicies() {}

    public static int adaptivePeriodCloseEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static double adaptivePeriodCloseEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAdaptivePeriodCloseEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
