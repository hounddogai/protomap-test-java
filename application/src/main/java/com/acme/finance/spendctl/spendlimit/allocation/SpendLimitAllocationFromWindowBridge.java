package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.spendctl.policybreach.manualbreachwindow.LegacyPolicyBreachWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitAllocationFromWindowBridge {
    private SpendLimitAllocationFromWindowBridge() {}

    public static Map<String, Double> summarizeLegacyPolicyBreachWindowsForAllocation(List<LegacyPolicyBreachWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPolicyBreachWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitAllocation> deriveSpendLimitAllocationsFromWindow(List<LegacyPolicyBreachWindow> items) {
        List<SpendLimitAllocation> out = new ArrayList<>();
        for (LegacyPolicyBreachWindow item : items) {
            SpendLimitAllocation derived = SpendLimitAllocations.newSpendLimitAllocation(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }
}
