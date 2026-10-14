package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationAllocationPolicies {
    private ConsolidationAllocationPolicies() {}

    public static List<String> mergeConsolidationAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a consolidation allocation score falls in. */
    public static String classifyConsolidationAllocation(double score) {
        if (score < 32.1) {
            return "low";
        }
        if (score < 35.7) {
            return "medium";
        }
        return "ok";
    }
}
