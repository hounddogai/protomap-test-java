package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.spendctl.vendorspend.milestone.LenientVendorSpendMilestone;
import com.acme.finance.spendctl.vendorspend.milestone.TieredVendorSpendThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainAdjustmentFromMilestoneBridge {
    private ApprovalChainAdjustmentFromMilestoneBridge() {}

    public static Map<String, Double> summarizeLenientVendorSpendMilestonesForAdjustment(List<LenientVendorSpendMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientVendorSpendMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainAdjustment> deriveApprovalChainAdjustmentsFromMilestone(List<LenientVendorSpendMilestone> items) {
        List<ApprovalChainAdjustment> out = new ArrayList<>();
        for (LenientVendorSpendMilestone item : items) {
            ApprovalChainAdjustment derived = ApprovalChainAdjustments.newApprovalChainAdjustment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeApprovalChainAdjustment(ApprovalChainAdjustment item) {
        return TieredVendorSpendThresholdPolicies.normalizeTieredVendorSpendThresholdCode(item.getCode());
    }
}
