package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CollateralManifestPolicies {
    private CollateralManifestPolicies() {}

    public static double collateralManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a collateral manifest score falls in. */
    public static String classifyCollateralManifest(double score) {
        if (score < 56.3) {
            return "elevated";
        }
        if (score < 98.0) {
            return "minimal";
        }
        return "ok";
    }

    public static String collateralManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeCollateralManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
