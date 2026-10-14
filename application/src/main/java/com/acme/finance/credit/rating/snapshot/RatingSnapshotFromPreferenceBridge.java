package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.credit.covenant.metric.CovenantRulePolicies;
import com.acme.finance.credit.covenant.metric.SeasonalCovenantPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingSnapshotFromPreferenceBridge {
    private RatingSnapshotFromPreferenceBridge() {}

    public static Map<String, Double> summarizeSeasonalCovenantPreferencesForSnapshot(List<SeasonalCovenantPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCovenantPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingSnapshot> deriveRatingSnapshotsFromPreference(List<SeasonalCovenantPreference> items) {
        List<RatingSnapshot> out = new ArrayList<>();
        for (SeasonalCovenantPreference item : items) {
            RatingSnapshot derived = RatingSnapshots.newRatingSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyRatingSnapshot(RatingSnapshot item) {
        return CovenantRulePolicies.classifyCovenantRule(item.weightedExposure());
    }
}
