package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.closeops.journal.audit.GlobalJournalGroup;
import com.acme.finance.closeops.journal.audit.GlobalJournalGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredAccrualManifestFromGroupBridge {
    private TieredAccrualManifestFromGroupBridge() {}

    public static Map<String, Double> summarizeGlobalJournalGroupsForManifest(List<GlobalJournalGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalJournalGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredAccrualManifest> deriveTieredAccrualManifestsFromGroup(List<GlobalJournalGroup> items) {
        List<TieredAccrualManifest> out = new ArrayList<>();
        for (GlobalJournalGroup item : items) {
            TieredAccrualManifest derived = TieredAccrualManifests.newTieredAccrualManifest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTieredAccrualManifest(TieredAccrualManifest item) {
        return GlobalJournalGroupPolicies.globalJournalGroupBucket(item.measuredValue());
    }
}
