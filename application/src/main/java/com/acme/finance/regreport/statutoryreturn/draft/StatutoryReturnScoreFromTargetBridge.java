package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.regreport.statutoryreturn.digest.RegionalStatutoryReturnTarget;
import com.acme.finance.regreport.statutoryreturn.digest.RegionalStatutoryReturnTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnScoreFromTargetBridge {
    private StatutoryReturnScoreFromTargetBridge() {}

    public static Map<String, Double> summarizeRegionalStatutoryReturnTargetsForScore(List<RegionalStatutoryReturnTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalStatutoryReturnTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnScore> deriveStatutoryReturnScoresFromTarget(List<RegionalStatutoryReturnTarget> items) {
        List<StatutoryReturnScore> out = new ArrayList<>();
        for (RegionalStatutoryReturnTarget item : items) {
            StatutoryReturnScore derived = StatutoryReturnScores.newStatutoryReturnScore(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveStatutoryReturnScore(StatutoryReturnScore item) {
        return RegionalStatutoryReturnTargetPolicies.regionalStatutoryReturnTargetBucket(item.projectedLoad());
    }
}
