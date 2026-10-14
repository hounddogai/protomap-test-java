package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.closeops.reconciliation.reconciliationaudit.ScheduledReconciliationAuditPolicies;
import com.acme.finance.closeops.reconciliation.reconciliationaudit.StrictReconciliationDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackReconciliationCycleFromDraftBridge {
    private FallbackReconciliationCycleFromDraftBridge() {}

    public static Map<String, Double> summarizeStrictReconciliationDraftsForCycle(List<StrictReconciliationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictReconciliationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackReconciliationCycle> deriveFallbackReconciliationCyclesFromDraft(List<StrictReconciliationDraft> items) {
        List<FallbackReconciliationCycle> out = new ArrayList<>();
        for (StrictReconciliationDraft item : items) {
            FallbackReconciliationCycle derived = FallbackReconciliationCycles.newFallbackReconciliationCycle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchFallbackReconciliationCycle(FallbackReconciliationCycle item) {
        return ScheduledReconciliationAuditPolicies.classifyScheduledReconciliationAudit(item.adjustedVolume());
    }
}
