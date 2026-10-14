package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.fpna.headcountplan.tier.HeadcountPlanTier;
import com.acme.finance.fpna.headcountplan.tier.RegionalHeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalScenarioSnapshotFromTierBridge {
    private SeasonalScenarioSnapshotFromTierBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanTiersForSnapshot(List<HeadcountPlanTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalScenarioSnapshot> deriveSeasonalScenarioSnapshotsFromTier(List<HeadcountPlanTier> items) {
        List<SeasonalScenarioSnapshot> out = new ArrayList<>();
        for (HeadcountPlanTier item : items) {
            SeasonalScenarioSnapshot derived = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleSeasonalScenarioSnapshot(SeasonalScenarioSnapshot item) {
        return RegionalHeadcountPlanManifestPolicies.regionalHeadcountPlanManifestBucket(item.projectedVolume());
    }
}
