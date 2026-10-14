package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.taxops.provision.reservation.ProvisionAssignmentPolicies;
import com.acme.finance.taxops.provision.reservation.ProvisionReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedFilingAllocationFromReservationBridge {
    private CappedFilingAllocationFromReservationBridge() {}

    public static Map<String, Double> summarizeProvisionReservationsForAllocation(List<ProvisionReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedFilingAllocation> deriveCappedFilingAllocationsFromReservation(List<ProvisionReservation> items) {
        List<CappedFilingAllocation> out = new ArrayList<>();
        for (ProvisionReservation item : items) {
            CappedFilingAllocation derived = CappedFilingAllocations.newCappedFilingAllocation(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileCappedFilingAllocation(CappedFilingAllocation item) {
        return ProvisionAssignmentPolicies.provisionAssignmentBucket(item.adjustedValue());
    }
}
