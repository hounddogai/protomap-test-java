package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.fpna.planversion.versionallocation.FallbackPlanVersionAllocation;
import com.acme.finance.fpna.planversion.versionallocation.RegionalPlanVersionAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceReservationFromAllocationBridge {
    private VarianceReservationFromAllocationBridge() {}

    public static Map<String, Double> summarizeFallbackPlanVersionAllocationsForReservation(List<FallbackPlanVersionAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPlanVersionAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceReservation> deriveVarianceReservationsFromAllocation(List<FallbackPlanVersionAllocation> items) {
        List<VarianceReservation> out = new ArrayList<>();
        for (FallbackPlanVersionAllocation item : items) {
            VarianceReservation derived = VarianceReservations.newVarianceReservation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeVarianceReservation(VarianceReservation item) {
        return RegionalPlanVersionAllocationPolicies.normalizeRegionalPlanVersionAllocationCode(item.getCode());
    }
}
