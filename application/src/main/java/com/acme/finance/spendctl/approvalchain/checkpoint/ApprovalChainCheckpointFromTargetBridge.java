package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.spendctl.spendlimit.target.SpendLimitEntryPolicies;
import com.acme.finance.spendctl.spendlimit.target.SpendLimitTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainCheckpointFromTargetBridge {
    private ApprovalChainCheckpointFromTargetBridge() {}

    public static Map<String, Double> summarizeSpendLimitTargetsForCheckpoint(List<SpendLimitTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainCheckpoint> deriveApprovalChainCheckpointsFromTarget(List<SpendLimitTarget> items) {
        List<ApprovalChainCheckpoint> out = new ArrayList<>();
        for (SpendLimitTarget item : items) {
            ApprovalChainCheckpoint derived = ApprovalChainCheckpoints.newApprovalChainCheckpoint(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planApprovalChainCheckpoint(ApprovalChainCheckpoint item) {
        return SpendLimitEntryPolicies.classifySpendLimitEntry(item.effectiveLoad());
    }
}
