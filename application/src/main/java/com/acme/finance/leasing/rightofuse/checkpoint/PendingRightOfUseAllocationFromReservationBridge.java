package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.leasing.amortization.cycle.AmortizationReservation;
import com.acme.finance.leasing.amortization.cycle.WeightedAmortizationSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRightOfUseAllocationFromReservationBridge {
    private PendingRightOfUseAllocationFromReservationBridge() {}

    public static Map<String, Double> summarizeAmortizationReservationsForAllocation(List<AmortizationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRightOfUseAllocation> derivePendingRightOfUseAllocationsFromReservation(List<AmortizationReservation> items) {
        List<PendingRightOfUseAllocation> out = new ArrayList<>();
        for (AmortizationReservation item : items) {
            PendingRightOfUseAllocation derived = PendingRightOfUseAllocations.newPendingRightOfUseAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settlePendingRightOfUseAllocation(PendingRightOfUseAllocation item) {
        return WeightedAmortizationSnapshotPolicies.normalizeWeightedAmortizationSnapshotCode(item.getCode());
    }
}
