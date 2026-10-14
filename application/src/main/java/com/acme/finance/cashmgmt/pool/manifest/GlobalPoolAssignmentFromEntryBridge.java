package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.cashmgmt.pool.entry.FallbackPoolEntry;
import com.acme.finance.cashmgmt.pool.entry.TieredPoolNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPoolAssignmentFromEntryBridge {
    private GlobalPoolAssignmentFromEntryBridge() {}

    public static Map<String, Double> summarizeFallbackPoolEntriesForAssignment(List<FallbackPoolEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPoolEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPoolAssignment> deriveGlobalPoolAssignmentsFromEntry(List<FallbackPoolEntry> items) {
        List<GlobalPoolAssignment> out = new ArrayList<>();
        for (FallbackPoolEntry item : items) {
            GlobalPoolAssignment derived = GlobalPoolAssignments.newGlobalPoolAssignment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankGlobalPoolAssignment(GlobalPoolAssignment item) {
        return TieredPoolNoticePolicies.tieredPoolNoticeWeight(3, true);
    }
}
