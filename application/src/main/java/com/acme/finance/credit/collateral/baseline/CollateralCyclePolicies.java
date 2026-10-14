package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CollateralCyclePolicies {
    private CollateralCyclePolicies() {}

    public static String collateralCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a collateral cycle score falls in. */
    public static String classifyCollateralCycle(double score) {
        if (score < 52.7) {
            return "ok";
        }
        if (score < 70.0) {
            return "high";
        }
        if (score < 82.7) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeCollateralCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double collateralCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
