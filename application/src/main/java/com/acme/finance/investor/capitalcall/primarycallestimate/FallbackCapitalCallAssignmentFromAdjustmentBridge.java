package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.investor.allocation.pendingallocationadjustment.CappedAllocationAdjustment;
import com.acme.finance.investor.allocation.pendingallocationadjustment.CappedAllocationAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCapitalCallAssignmentFromAdjustmentBridge {
    private FallbackCapitalCallAssignmentFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeCappedAllocationAdjustmentsForAssignment(List<CappedAllocationAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedAllocationAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCapitalCallAssignment> deriveFallbackCapitalCallAssignmentsFromAdjustment(List<CappedAllocationAdjustment> items) {
        List<FallbackCapitalCallAssignment> out = new ArrayList<>();
        for (CappedAllocationAdjustment item : items) {
            FallbackCapitalCallAssignment derived = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFallbackCapitalCallAssignment(FallbackCapitalCallAssignment item) {
        return CappedAllocationAdjustmentPolicies.classifyCappedAllocationAdjustment(item.netExposure());
    }
}
