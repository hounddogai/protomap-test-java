package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.closeops.periodclose.closewindow.GlobalPeriodCloseMapping;
import com.acme.finance.closeops.periodclose.closewindow.PeriodCloseMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledPeriodCloseAllocationFromMappingBridge {
    private ScheduledPeriodCloseAllocationFromMappingBridge() {}

    public static Map<String, Double> summarizeGlobalPeriodCloseMappingsForAllocation(List<GlobalPeriodCloseMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalPeriodCloseMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledPeriodCloseAllocation> deriveScheduledPeriodCloseAllocationsFromMapping(List<GlobalPeriodCloseMapping> items) {
        List<ScheduledPeriodCloseAllocation> out = new ArrayList<>();
        for (GlobalPeriodCloseMapping item : items) {
            ScheduledPeriodCloseAllocation derived = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleScheduledPeriodCloseAllocation(ScheduledPeriodCloseAllocation item) {
        return PeriodCloseMilestonePolicies.classifyPeriodCloseMilestone(item.netLoad());
    }
}
