package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.spendctl.purchasecard.review.PurchaseCardAllocationPolicies;
import com.acme.finance.spendctl.purchasecard.review.PurchaseCardMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainExceptionFromMilestoneBridge {
    private ApprovalChainExceptionFromMilestoneBridge() {}

    public static Map<String, Double> summarizePurchaseCardMilestonesForException(List<PurchaseCardMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainException> deriveApprovalChainExceptionsFromMilestone(List<PurchaseCardMilestone> items) {
        List<ApprovalChainException> out = new ArrayList<>();
        for (PurchaseCardMilestone item : items) {
            ApprovalChainException derived = ApprovalChainExceptions.newApprovalChainException(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileApprovalChainException(ApprovalChainException item) {
        return PurchaseCardAllocationPolicies.classifyPurchaseCardAllocation(item.effectiveTotal());
    }
}
