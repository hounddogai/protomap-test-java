package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.closeops.journal.mapping.JournalBundle;
import com.acme.finance.closeops.journal.mapping.TieredJournalSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualSnapshotFromBundleBridge {
    private AccrualSnapshotFromBundleBridge() {}

    public static Map<String, Double> summarizeJournalBundlesForSnapshot(List<JournalBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualSnapshot> deriveAccrualSnapshotsFromBundle(List<JournalBundle> items) {
        List<AccrualSnapshot> out = new ArrayList<>();
        for (JournalBundle item : items) {
            AccrualSnapshot derived = AccrualSnapshots.newAccrualSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyAccrualSnapshotExtra(AccrualSnapshot item) {
        return TieredJournalSummaryPolicies.tieredJournalSummaryWeight(9, true);
    }
}
