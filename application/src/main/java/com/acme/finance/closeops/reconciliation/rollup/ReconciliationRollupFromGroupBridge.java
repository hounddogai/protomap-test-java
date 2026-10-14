package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.closeops.journal.audit.GlobalJournalGroup;
import com.acme.finance.closeops.journal.audit.GlobalJournalGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationRollupFromGroupBridge {
    private ReconciliationRollupFromGroupBridge() {}

    public static Map<String, Double> summarizeGlobalJournalGroupsForRollup(List<GlobalJournalGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalJournalGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationRollup> deriveReconciliationRollupsFromGroup(List<GlobalJournalGroup> items) {
        List<ReconciliationRollup> out = new ArrayList<>();
        for (GlobalJournalGroup item : items) {
            ReconciliationRollup derived = ReconciliationRollups.newReconciliationRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planReconciliationRollup(ReconciliationRollup item) {
        return GlobalJournalGroupPolicies.globalJournalGroupBucket(item.measuredValue());
    }
}
