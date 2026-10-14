package com.acme.finance.revrec.schedule.group;

import com.acme.finance.revrec.standaloneprice.digest.StandalonePriceDigest;
import com.acme.finance.revrec.standaloneprice.digest.StandalonePriceSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleScoreFromDigestBridge {
    private ScheduleScoreFromDigestBridge() {}

    public static Map<String, Double> summarizeStandalonePriceDigestsForScore(List<StandalonePriceDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleScore> deriveScheduleScoresFromDigest(List<StandalonePriceDigest> items) {
        List<ScheduleScore> out = new ArrayList<>();
        for (StandalonePriceDigest item : items) {
            ScheduleScore derived = ScheduleScores.newScheduleScore(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyScheduleScore(ScheduleScore item) {
        return StandalonePriceSnapshotPolicies.classifyStandalonePriceSnapshot(item.projectedLoad());
    }
}
