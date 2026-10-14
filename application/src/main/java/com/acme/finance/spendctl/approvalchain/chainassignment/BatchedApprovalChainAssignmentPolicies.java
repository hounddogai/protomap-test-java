package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainAssignmentPolicies {
    private BatchedApprovalChainAssignmentPolicies() {}

    /** Names the band a batched approval chain assignment score falls in. */
    public static String classifyBatchedApprovalChainAssignment(double score) {
        if (score < 18.7) {
            return "ok";
        }
        if (score < 39.6) {
            return "critical";
        }
        if (score < 96.4) {
            return "elevated";
        }
        return "minimal";
    }

    public static List<String> mergeBatchedApprovalChainAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
