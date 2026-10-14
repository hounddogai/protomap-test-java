package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.closeops.journal.forecast.DefaultJournalBundle;
import com.acme.finance.closeops.journal.forecast.JournalProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAccrualSnapshotFromBundleBridge {
    private LegacyAccrualSnapshotFromBundleBridge() {}

    public static Map<String, Double> summarizeDefaultJournalBundlesForSnapshot(List<DefaultJournalBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultJournalBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAccrualSnapshot> deriveLegacyAccrualSnapshotsFromBundle(List<DefaultJournalBundle> items) {
        List<LegacyAccrualSnapshot> out = new ArrayList<>();
        for (DefaultJournalBundle item : items) {
            LegacyAccrualSnapshot derived = LegacyAccrualSnapshots.newLegacyAccrualSnapshot(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateLegacyAccrualSnapshot(LegacyAccrualSnapshot item) {
        return JournalProposalPolicies.journalProposalBucket(item.projectedLoad());
    }
}
