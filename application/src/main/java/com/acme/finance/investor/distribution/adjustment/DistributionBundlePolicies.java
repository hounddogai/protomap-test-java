package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionBundlePolicies {
    private DistributionBundlePolicies() {}

    /** Names the band a distribution bundle score falls in. */
    public static String classifyDistributionBundle(double score) {
        if (score < 79.5) {
            return "elevated";
        }
        if (score < 82.0) {
            return "ok";
        }
        return "low";
    }

    public static List<String> mergeDistributionBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
