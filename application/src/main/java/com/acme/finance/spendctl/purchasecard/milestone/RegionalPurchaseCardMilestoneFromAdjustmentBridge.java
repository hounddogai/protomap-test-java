package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.spendctl.approvalchain.summary.CappedApprovalChainCheckpointPolicies;
import com.acme.finance.spendctl.approvalchain.summary.GlobalApprovalChainAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalPurchaseCardMilestoneFromAdjustmentBridge {
    private RegionalPurchaseCardMilestoneFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainAdjustmentsForMilestone(List<GlobalApprovalChainAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalPurchaseCardMilestone> deriveRegionalPurchaseCardMilestonesFromAdjustment(List<GlobalApprovalChainAdjustment> items) {
        List<RegionalPurchaseCardMilestone> out = new ArrayList<>();
        for (GlobalApprovalChainAdjustment item : items) {
            RegionalPurchaseCardMilestone derived = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleRegionalPurchaseCardMilestone(RegionalPurchaseCardMilestone item) {
        return CappedApprovalChainCheckpointPolicies.cappedApprovalChainCheckpointWeight(6, true);
    }
}
