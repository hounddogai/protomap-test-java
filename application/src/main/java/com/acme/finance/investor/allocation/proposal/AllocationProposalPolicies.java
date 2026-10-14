package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationProposalPolicies {
    private AllocationProposalPolicies() {}

    /** Names the band a allocation proposal score falls in. */
    public static String classifyAllocationProposal(double score) {
        if (score < 20.4) {
            return "watch";
        }
        if (score < 65.9) {
            return "low";
        }
        return "medium";
    }

    public static List<String> mergeAllocationProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
