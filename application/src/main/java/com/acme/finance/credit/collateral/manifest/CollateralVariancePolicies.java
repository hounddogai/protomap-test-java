package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CollateralVariancePolicies {
    private CollateralVariancePolicies() {}

    public static List<String> mergeCollateralVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String collateralVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a collateral variance score falls in. */
    public static String classifyCollateralVariance(double score) {
        if (score < 6.0) {
            return "ok";
        }
        if (score < 66.1) {
            return "low";
        }
        return "critical";
    }
}
