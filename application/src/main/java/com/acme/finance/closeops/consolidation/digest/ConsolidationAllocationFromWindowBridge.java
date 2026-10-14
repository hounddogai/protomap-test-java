package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.closeops.accrual.window.AccrualAllocationPolicies;
import com.acme.finance.closeops.accrual.window.RollingAccrualWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationAllocationFromWindowBridge {
    private ConsolidationAllocationFromWindowBridge() {}

    public static Map<String, Double> summarizeRollingAccrualWindowsForAllocation(List<RollingAccrualWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingAccrualWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationAllocation> deriveConsolidationAllocationsFromWindow(List<RollingAccrualWindow> items) {
        List<ConsolidationAllocation> out = new ArrayList<>();
        for (RollingAccrualWindow item : items) {
            ConsolidationAllocation derived = ConsolidationAllocations.newConsolidationAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleConsolidationAllocation(ConsolidationAllocation item) {
        return AccrualAllocationPolicies.normalizeAccrualAllocationCode(item.getCode());
    }
}
