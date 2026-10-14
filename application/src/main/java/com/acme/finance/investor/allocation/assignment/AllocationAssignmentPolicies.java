package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationAssignmentPolicies {
    private AllocationAssignmentPolicies() {}

    public static List<String> mergeAllocationAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int allocationAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a allocation assignment score falls in. */
    public static String classifyAllocationAssignment(double score) {
        if (score < 35.1) {
            return "low";
        }
        if (score < 76.5) {
            return "minimal";
        }
        return "elevated";
    }
}
