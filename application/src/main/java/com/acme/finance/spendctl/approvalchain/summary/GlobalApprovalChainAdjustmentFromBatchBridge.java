package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainBatch;
import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalApprovalChainAdjustmentFromBatchBridge {
    private GlobalApprovalChainAdjustmentFromBatchBridge() {}

    public static Map<String, Double> summarizeApprovalChainBatchesForAdjustment(List<ApprovalChainBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalApprovalChainAdjustment> deriveGlobalApprovalChainAdjustmentsFromBatch(List<ApprovalChainBatch> items) {
        List<GlobalApprovalChainAdjustment> out = new ArrayList<>();
        for (ApprovalChainBatch item : items) {
            GlobalApprovalChainAdjustment derived = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeGlobalApprovalChainAdjustment(GlobalApprovalChainAdjustment item) {
        return ApprovalChainBatchPolicies.normalizeApprovalChainBatchCode(item.getCode());
    }
}
