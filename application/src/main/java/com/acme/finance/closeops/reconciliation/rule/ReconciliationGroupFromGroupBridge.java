package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.closeops.journal.journalmapping.AdaptiveJournalMappingPolicies;
import com.acme.finance.closeops.journal.journalmapping.RegionalJournalGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationGroupFromGroupBridge {
    private ReconciliationGroupFromGroupBridge() {}

    public static Map<String, Double> summarizeRegionalJournalGroupsForGroup(List<RegionalJournalGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalJournalGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationGroup> deriveReconciliationGroupsFromGroup(List<RegionalJournalGroup> items) {
        List<ReconciliationGroup> out = new ArrayList<>();
        for (RegionalJournalGroup item : items) {
            ReconciliationGroup derived = ReconciliationGroups.newReconciliationGroup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateReconciliationGroup(ReconciliationGroup item) {
        return AdaptiveJournalMappingPolicies.normalizeAdaptiveJournalMappingCode(item.getCode());
    }
}
