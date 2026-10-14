package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingAdjustmentPolicies {
    private WithholdingAdjustmentPolicies() {}

    public static List<String> mergeWithholdingAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double withholdingAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String withholdingAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
