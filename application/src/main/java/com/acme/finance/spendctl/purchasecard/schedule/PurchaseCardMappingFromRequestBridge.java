package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.spendctl.approvalchain.chainquota.ApprovalChainRequest;
import com.acme.finance.spendctl.approvalchain.chainquota.CappedApprovalChainSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardMappingFromRequestBridge {
    private PurchaseCardMappingFromRequestBridge() {}

    public static Map<String, Double> summarizeApprovalChainRequestsForMapping(List<ApprovalChainRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardMapping> derivePurchaseCardMappingsFromRequest(List<ApprovalChainRequest> items) {
        List<PurchaseCardMapping> out = new ArrayList<>();
        for (ApprovalChainRequest item : items) {
            PurchaseCardMapping derived = PurchaseCardMappings.newPurchaseCardMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcilePurchaseCardMapping(PurchaseCardMapping item) {
        return CappedApprovalChainSummaryPolicies.cappedApprovalChainSummaryWeight(9, true);
    }
}
