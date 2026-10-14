package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationCheckpointPolicies {
    private AllocationCheckpointPolicies() {}

    /** Names the band a allocation checkpoint score falls in. */
    public static String classifyAllocationCheckpoint(double score) {
        if (score < 43.9) {
            return "elevated";
        }
        if (score < 83.5) {
            return "watch";
        }
        if (score < 92.4) {
            return "ok";
        }
        return "high";
    }

    public static List<String> mergeAllocationCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
