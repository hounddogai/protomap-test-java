package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainBundlePolicies;
import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingReceiptReservationFromMappingBridge {
    private RollingReceiptReservationFromMappingBridge() {}

    public static Map<String, Double> summarizeApprovalChainMappingsForReservation(List<ApprovalChainMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingReceiptReservation> deriveRollingReceiptReservationsFromMapping(List<ApprovalChainMapping> items) {
        List<RollingReceiptReservation> out = new ArrayList<>();
        for (ApprovalChainMapping item : items) {
            RollingReceiptReservation derived = RollingReceiptReservations.newRollingReceiptReservation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRollingReceiptReservation(RollingReceiptReservation item) {
        return ApprovalChainBundlePolicies.classifyApprovalChainBundle(item.measuredValue());
    }
}
