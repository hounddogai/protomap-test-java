package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ExposureAdjustmentPolicies {
    private ExposureAdjustmentPolicies() {}

    public static double exposureAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeExposureAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a exposure adjustment score falls in. */
    public static String classifyExposureAdjustment(double score) {
        if (score < 47.3) {
            return "watch";
        }
        if (score < 93.0) {
            return "low";
        }
        return "ok";
    }
}
