package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.closeops.accrual.window.AccrualAllocation;
import com.acme.finance.closeops.accrual.window.AccrualAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationOverrideFromAllocationBridge {
    private ReconciliationOverrideFromAllocationBridge() {}

    public static Map<String, Double> summarizeAccrualAllocationsForOverride(List<AccrualAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationOverride> deriveReconciliationOverridesFromAllocation(List<AccrualAllocation> items) {
        List<ReconciliationOverride> out = new ArrayList<>();
        for (AccrualAllocation item : items) {
            ReconciliationOverride derived = ReconciliationOverrides.newReconciliationOverride(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreReconciliationOverride(ReconciliationOverride item) {
        return AccrualAllocationPolicies.normalizeAccrualAllocationCode(item.getCode());
    }
}
