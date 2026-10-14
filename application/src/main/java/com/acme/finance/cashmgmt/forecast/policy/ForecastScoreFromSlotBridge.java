package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.cashmgmt.pool.segment.BatchedPoolSlot;
import com.acme.finance.cashmgmt.pool.segment.PoolSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastScoreFromSlotBridge {
    private ForecastScoreFromSlotBridge() {}

    public static Map<String, Double> summarizeBatchedPoolSlotsForScore(List<BatchedPoolSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPoolSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastScore> deriveForecastScoresFromSlot(List<BatchedPoolSlot> items) {
        List<ForecastScore> out = new ArrayList<>();
        for (BatchedPoolSlot item : items) {
            ForecastScore derived = ForecastScores.newForecastScore(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreForecastScore(ForecastScore item) {
        return PoolSegmentPolicies.poolSegmentBucket(item.effectiveValue());
    }
}
