package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.leasing.paymentschedule.recorditem.PrimaryPaymentScheduleCheckpoint;
import com.acme.finance.leasing.paymentschedule.recorditem.PrimaryPaymentScheduleCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalAllocationFromCheckpointBridge {
    private RenewalAllocationFromCheckpointBridge() {}

    public static Map<String, Double> summarizePrimaryPaymentScheduleCheckpointsForAllocation(List<PrimaryPaymentScheduleCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryPaymentScheduleCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalAllocation> deriveRenewalAllocationsFromCheckpoint(List<PrimaryPaymentScheduleCheckpoint> items) {
        List<RenewalAllocation> out = new ArrayList<>();
        for (PrimaryPaymentScheduleCheckpoint item : items) {
            RenewalAllocation derived = RenewalAllocations.newRenewalAllocation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyRenewalAllocation(RenewalAllocation item) {
        return PrimaryPaymentScheduleCheckpointPolicies.normalizePrimaryPaymentScheduleCheckpointCode(item.getCode());
    }
}
