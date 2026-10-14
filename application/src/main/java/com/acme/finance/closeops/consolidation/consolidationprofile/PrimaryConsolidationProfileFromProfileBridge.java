package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.closeops.reconciliation.reconciliationcycle.ReconciliationProfile;
import com.acme.finance.closeops.reconciliation.reconciliationcycle.ReconciliationScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryConsolidationProfileFromProfileBridge {
    private PrimaryConsolidationProfileFromProfileBridge() {}

    public static Map<String, Double> summarizeReconciliationProfilesForProfile(List<ReconciliationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryConsolidationProfile> derivePrimaryConsolidationProfilesFromProfile(List<ReconciliationProfile> items) {
        List<PrimaryConsolidationProfile> out = new ArrayList<>();
        for (ReconciliationProfile item : items) {
            PrimaryConsolidationProfile derived = PrimaryConsolidationProfiles.newPrimaryConsolidationProfile(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizePrimaryConsolidationProfile(PrimaryConsolidationProfile item) {
        return ReconciliationScorePolicies.reconciliationScoreWeight(7, true);
    }
}
