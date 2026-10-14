package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.closeops.consolidation.segment.ConsolidationClaimPolicies;
import com.acme.finance.closeops.consolidation.segment.PendingConsolidationAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationAdjustmentFromAllocationBridge {
    private ReconciliationAdjustmentFromAllocationBridge() {}

    public static Map<String, Double> summarizePendingConsolidationAllocationsForAdjustment(List<PendingConsolidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingConsolidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationAdjustment> deriveReconciliationAdjustmentsFromAllocation(List<PendingConsolidationAllocation> items) {
        List<ReconciliationAdjustment> out = new ArrayList<>();
        for (PendingConsolidationAllocation item : items) {
            ReconciliationAdjustment derived = ReconciliationAdjustments.newReconciliationAdjustment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planReconciliationAdjustment(ReconciliationAdjustment item) {
        return ConsolidationClaimPolicies.classifyConsolidationClaim(item.weightedTotal());
    }
}
