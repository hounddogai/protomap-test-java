package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.spendctl.approvalchain.chainassignment.ApprovalChainAdjustmentPolicies;
import com.acme.finance.spendctl.approvalchain.chainassignment.ApprovalChainPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachSlotFromPolicyBridge {
    private PolicyBreachSlotFromPolicyBridge() {}

    public static Map<String, Double> summarizeApprovalChainPoliciesForSlot(List<ApprovalChainPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachSlot> derivePolicyBreachSlotsFromPolicy(List<ApprovalChainPolicy> items) {
        List<PolicyBreachSlot> out = new ArrayList<>();
        for (ApprovalChainPolicy item : items) {
            PolicyBreachSlot derived = PolicyBreachSlots.newPolicyBreachSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolvePolicyBreachSlot(PolicyBreachSlot item) {
        return ApprovalChainAdjustmentPolicies.approvalChainAdjustmentWeight(9, true);
    }
}
