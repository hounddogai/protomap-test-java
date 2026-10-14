package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.cashmgmt.pool.notice.StrictPoolOverride;
import com.acme.finance.cashmgmt.pool.notice.StrictPoolOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPoolScoreFromOverrideBridge {
    private ManualPoolScoreFromOverrideBridge() {}

    public static Map<String, Double> summarizeStrictPoolOverridesForScore(List<StrictPoolOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictPoolOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPoolScore> deriveManualPoolScoresFromOverride(List<StrictPoolOverride> items) {
        List<ManualPoolScore> out = new ArrayList<>();
        for (StrictPoolOverride item : items) {
            ManualPoolScore derived = ManualPoolScores.newManualPoolScore(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitManualPoolScore(ManualPoolScore item) {
        return StrictPoolOverridePolicies.classifyStrictPoolOverride(item.effectiveTotal());
    }
}
