package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.revrec.standaloneprice.manifest.CappedStandalonePriceClaimPolicies;
import com.acme.finance.revrec.standaloneprice.manifest.StandalonePriceManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDeferralSnapshotFromManifestBridge {
    private TieredDeferralSnapshotFromManifestBridge() {}

    public static Map<String, Double> summarizeStandalonePriceManifestsForSnapshot(List<StandalonePriceManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDeferralSnapshot> deriveTieredDeferralSnapshotsFromManifest(List<StandalonePriceManifest> items) {
        List<TieredDeferralSnapshot> out = new ArrayList<>();
        for (StandalonePriceManifest item : items) {
            TieredDeferralSnapshot derived = TieredDeferralSnapshots.newTieredDeferralSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredDeferralSnapshot(TieredDeferralSnapshot item) {
        return CappedStandalonePriceClaimPolicies.classifyCappedStandalonePriceClaim(item.weightedVolume());
    }
}
