package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.spendctl.policybreach.adjustment.CappedPolicyBreachClaim;
import com.acme.finance.spendctl.policybreach.adjustment.CappedPolicyBreachMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientApprovalChainSlotFromClaimBridge {
    private LenientApprovalChainSlotFromClaimBridge() {}

    public static Map<String, Double> summarizeCappedPolicyBreachClaimsForSlot(List<CappedPolicyBreachClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedPolicyBreachClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LenientApprovalChainSlot> deriveLenientApprovalChainSlotsFromClaim(List<CappedPolicyBreachClaim> items) {
        List<LenientApprovalChainSlot> out = new ArrayList<>();
        for (CappedPolicyBreachClaim item : items) {
            LenientApprovalChainSlot derived = LenientApprovalChainSlots.newLenientApprovalChainSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleLenientApprovalChainSlot(LenientApprovalChainSlot item) {
        return CappedPolicyBreachMetricPolicies.cappedPolicyBreachMetricWeight(7, true);
    }
}
