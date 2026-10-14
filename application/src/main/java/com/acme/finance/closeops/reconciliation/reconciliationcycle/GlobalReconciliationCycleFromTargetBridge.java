package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.closeops.consolidation.consolidationtarget.ConsolidationBudgetPolicies;
import com.acme.finance.closeops.consolidation.consolidationtarget.StrictConsolidationTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalReconciliationCycleFromTargetBridge {
    private GlobalReconciliationCycleFromTargetBridge() {}

    public static Map<String, Double> summarizeStrictConsolidationTargetsForCycle(List<StrictConsolidationTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictConsolidationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalReconciliationCycle> deriveGlobalReconciliationCyclesFromTarget(List<StrictConsolidationTarget> items) {
        List<GlobalReconciliationCycle> out = new ArrayList<>();
        for (StrictConsolidationTarget item : items) {
            GlobalReconciliationCycle derived = GlobalReconciliationCycles.newGlobalReconciliationCycle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyGlobalReconciliationCycle(GlobalReconciliationCycle item) {
        return ConsolidationBudgetPolicies.normalizeConsolidationBudgetCode(item.getCode());
    }
}
