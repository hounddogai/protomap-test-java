package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.spendctl.approvalchain.profile.ApprovalChainAllocation;
import com.acme.finance.spendctl.approvalchain.profile.ApprovalChainThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendReservationFromAllocationBridge {
    private VendorSpendReservationFromAllocationBridge() {}

    public static Map<String, Double> summarizeApprovalChainAllocationsForReservation(List<ApprovalChainAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendReservation> deriveVendorSpendReservationsFromAllocation(List<ApprovalChainAllocation> items) {
        List<VendorSpendReservation> out = new ArrayList<>();
        for (ApprovalChainAllocation item : items) {
            VendorSpendReservation derived = VendorSpendReservations.newVendorSpendReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileVendorSpendReservation(VendorSpendReservation item) {
        return ApprovalChainThresholdPolicies.classifyApprovalChainThreshold(item.weightedExposure());
    }
}
