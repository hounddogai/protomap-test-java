package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationAllocationPolicies {
    private ScheduledConsolidationAllocationPolicies() {}

    public static List<String> mergeScheduledConsolidationAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled consolidation allocation score falls in. */
    public static String classifyScheduledConsolidationAllocation(double score) {
        if (score < 38.8) {
            return "high";
        }
        if (score < 85.1) {
            return "low";
        }
        return "medium";
    }
}
