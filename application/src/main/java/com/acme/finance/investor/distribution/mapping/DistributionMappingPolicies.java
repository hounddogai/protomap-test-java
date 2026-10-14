package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionMappingPolicies {
    private DistributionMappingPolicies() {}

    public static List<String> mergeDistributionMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a distribution mapping score falls in. */
    public static String classifyDistributionMapping(double score) {
        if (score < 49.0) {
            return "high";
        }
        if (score < 50.7) {
            return "ok";
        }
        if (score < 68.5) {
            return "watch";
        }
        return "minimal";
    }
}
