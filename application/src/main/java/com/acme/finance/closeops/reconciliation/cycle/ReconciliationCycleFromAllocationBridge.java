package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.closeops.consolidation.allocation.FallbackConsolidationAllocation;
import com.acme.finance.closeops.consolidation.allocation.ScheduledConsolidationAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationCycleFromAllocationBridge {
    private ReconciliationCycleFromAllocationBridge() {}

    public static Map<String, Double> summarizeFallbackConsolidationAllocationsForCycle(List<FallbackConsolidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackConsolidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationCycle> deriveReconciliationCyclesFromAllocation(List<FallbackConsolidationAllocation> items) {
        List<ReconciliationCycle> out = new ArrayList<>();
        for (FallbackConsolidationAllocation item : items) {
            ReconciliationCycle derived = ReconciliationCycles.newReconciliationCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceReconciliationCycle(ReconciliationCycle item) {
        return ScheduledConsolidationAllocationPolicies.classifyScheduledConsolidationAllocation(item.measuredValue());
    }
}
