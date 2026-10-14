package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingRightOfUseAllocationPolicies {
    private PendingRightOfUseAllocationPolicies() {}

    public static List<String> mergePendingRightOfUseAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a pending right of use allocation score falls in. */
    public static String classifyPendingRightOfUseAllocation(double score) {
        if (score < 3.2) {
            return "elevated";
        }
        if (score < 9.8) {
            return "high";
        }
        if (score < 58.3) {
            return "medium";
        }
        if (score < 87.6) {
            return "critical";
        }
        return "low";
    }
}
