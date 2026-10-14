package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.cashmgmt.liquidity.liquiditymapping.GlobalLiquidityMappingPolicies;
import com.acme.finance.cashmgmt.liquidity.liquiditymapping.ManualLiquidityMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPoolScoreFromMetricBridge {
    private ManualPoolScoreFromMetricBridge() {}

    public static Map<String, Double> summarizeManualLiquidityMetricsForScore(List<ManualLiquidityMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualLiquidityMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPoolScore> deriveManualPoolScoresFromMetric(List<ManualLiquidityMetric> items) {
        List<ManualPoolScore> out = new ArrayList<>();
        for (ManualLiquidityMetric item : items) {
            ManualPoolScore derived = ManualPoolScores.newManualPoolScore(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planManualPoolScore(ManualPoolScore item) {
        return GlobalLiquidityMappingPolicies.normalizeGlobalLiquidityMappingCode(item.getCode());
    }
}
