package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.spendctl.approvalchain.chainassignment.ApprovalChainAdjustment;
import com.acme.finance.spendctl.approvalchain.chainassignment.ApprovalChainOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptCheckpointFromAdjustmentBridge {
    private ReceiptCheckpointFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeApprovalChainAdjustmentsForCheckpoint(List<ApprovalChainAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptCheckpoint> deriveReceiptCheckpointsFromAdjustment(List<ApprovalChainAdjustment> items) {
        List<ReceiptCheckpoint> out = new ArrayList<>();
        for (ApprovalChainAdjustment item : items) {
            ReceiptCheckpoint derived = ReceiptCheckpoints.newReceiptCheckpoint(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeReceiptCheckpoint(ReceiptCheckpoint item) {
        return ApprovalChainOverridePolicies.normalizeApprovalChainOverrideCode(item.getCode());
    }
}
