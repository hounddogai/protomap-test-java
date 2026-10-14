package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.closeops.reconciliation.milestone.ReconciliationEntry;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationCycleFromEntryBridge {
    private EliminationCycleFromEntryBridge() {}

    public static Map<String, Double> summarizeReconciliationEntriesForCycle(List<ReconciliationEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationCycle> deriveEliminationCyclesFromEntry(List<ReconciliationEntry> items) {
        List<EliminationCycle> out = new ArrayList<>();
        for (ReconciliationEntry item : items) {
            EliminationCycle derived = EliminationCycles.newEliminationCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceEliminationCycle(EliminationCycle item) {
        return ReconciliationMilestonePolicies.classifyReconciliationMilestone(item.measuredValue());
    }
}
