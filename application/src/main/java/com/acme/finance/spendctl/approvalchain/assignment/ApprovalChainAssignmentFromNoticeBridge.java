package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardMetricPolicies;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainAssignmentFromNoticeBridge {
    private ApprovalChainAssignmentFromNoticeBridge() {}

    public static Map<String, Double> summarizePurchaseCardNoticesForAssignment(List<PurchaseCardNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainAssignment> deriveApprovalChainAssignmentsFromNotice(List<PurchaseCardNotice> items) {
        List<ApprovalChainAssignment> out = new ArrayList<>();
        for (PurchaseCardNotice item : items) {
            ApprovalChainAssignment derived = ApprovalChainAssignments.newApprovalChainAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveApprovalChainAssignment(ApprovalChainAssignment item) {
        return PurchaseCardMetricPolicies.classifyPurchaseCardMetric(item.measuredValue());
    }
}
