package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingLeaseProposalPolicies {
    private PendingLeaseProposalPolicies() {}

    public static List<String> mergePendingLeaseProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a pending lease proposal score falls in. */
    public static String classifyPendingLeaseProposal(double score) {
        if (score < 30.7) {
            return "watch";
        }
        if (score < 42.2) {
            return "elevated";
        }
        if (score < 48.5) {
            return "critical";
        }
        if (score < 68.8) {
            return "minimal";
        }
        return "low";
    }
}
