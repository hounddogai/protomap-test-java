package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.closeops.reconciliation.agreement.ReconciliationSnapshot;
import com.acme.finance.closeops.reconciliation.agreement.RegionalReconciliationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalJournalGroupFromSnapshotBridge {
    private RegionalJournalGroupFromSnapshotBridge() {}

    public static Map<String, Double> summarizeReconciliationSnapshotsForGroup(List<ReconciliationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalJournalGroup> deriveRegionalJournalGroupsFromSnapshot(List<ReconciliationSnapshot> items) {
        List<RegionalJournalGroup> out = new ArrayList<>();
        for (ReconciliationSnapshot item : items) {
            RegionalJournalGroup derived = RegionalJournalGroups.newRegionalJournalGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalJournalGroup(RegionalJournalGroup item) {
        return RegionalReconciliationExceptionPolicies.regionalReconciliationExceptionBucket(item.weightedTotal());
    }
}
