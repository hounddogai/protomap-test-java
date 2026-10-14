package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackPoolGroupPolicies {
    private FallbackPoolGroupPolicies() {}

    public static List<String> mergeFallbackPoolGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fallback pool group score falls in. */
    public static String classifyFallbackPoolGroup(double score) {
        if (score < 56.6) {
            return "critical";
        }
        if (score < 63.6) {
            return "minimal";
        }
        return "high";
    }
}
