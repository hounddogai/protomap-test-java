package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.spendctl.receipt.score.CappedReceiptScorePolicies;
import com.acme.finance.spendctl.receipt.score.ReceiptReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainAllocationFromReservationBridge {
    private ApprovalChainAllocationFromReservationBridge() {}

    public static Map<String, Double> summarizeReceiptReservationsForAllocation(List<ReceiptReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainAllocation> deriveApprovalChainAllocationsFromReservation(List<ReceiptReservation> items) {
        List<ApprovalChainAllocation> out = new ArrayList<>();
        for (ReceiptReservation item : items) {
            ApprovalChainAllocation derived = ApprovalChainAllocations.newApprovalChainAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreApprovalChainAllocation(ApprovalChainAllocation item) {
        return CappedReceiptScorePolicies.cappedReceiptScoreWeight(6, true);
    }
}
