package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.closeops.reconciliation.reconciliationcycle.GlobalReconciliationCycle;
import com.acme.finance.closeops.reconciliation.reconciliationcycle.ReconciliationProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledEliminationSlotFromCycleBridge {
    private ScheduledEliminationSlotFromCycleBridge() {}

    public static Map<String, Double> summarizeGlobalReconciliationCyclesForSlot(List<GlobalReconciliationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalReconciliationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledEliminationSlot> deriveScheduledEliminationSlotsFromCycle(List<GlobalReconciliationCycle> items) {
        List<ScheduledEliminationSlot> out = new ArrayList<>();
        for (GlobalReconciliationCycle item : items) {
            ScheduledEliminationSlot derived = ScheduledEliminationSlots.newScheduledEliminationSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeScheduledEliminationSlot(ScheduledEliminationSlot item) {
        return ReconciliationProfilePolicies.reconciliationProfileBucket(item.weightedValue());
    }
}
