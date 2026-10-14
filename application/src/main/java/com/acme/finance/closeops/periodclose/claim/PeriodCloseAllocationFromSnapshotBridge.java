package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.closeops.periodclose.window.PeriodCloseAuditPolicies;
import com.acme.finance.closeops.periodclose.window.PeriodCloseSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseAllocationFromSnapshotBridge {
    private PeriodCloseAllocationFromSnapshotBridge() {}

    public static Map<String, Double> summarizePeriodCloseSnapshotsForAllocation(List<PeriodCloseSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseAllocation> derivePeriodCloseAllocationsFromSnapshot(List<PeriodCloseSnapshot> items) {
        List<PeriodCloseAllocation> out = new ArrayList<>();
        for (PeriodCloseSnapshot item : items) {
            PeriodCloseAllocation derived = PeriodCloseAllocations.newPeriodCloseAllocation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchPeriodCloseAllocation(PeriodCloseAllocation item) {
        return PeriodCloseAuditPolicies.periodCloseAuditWeight(8, true);
    }
}
