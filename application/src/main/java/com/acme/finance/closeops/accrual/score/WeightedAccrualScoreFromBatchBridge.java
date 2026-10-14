package com.acme.finance.closeops.accrual.score;

import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatch;
import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedAccrualScoreFromBatchBridge {
    private WeightedAccrualScoreFromBatchBridge() {}

    public static Map<String, Double> summarizeLegacyPeriodCloseBatchesForScore(List<LegacyPeriodCloseBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPeriodCloseBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedAccrualScore> deriveWeightedAccrualScoresFromBatch(List<LegacyPeriodCloseBatch> items) {
        List<WeightedAccrualScore> out = new ArrayList<>();
        for (LegacyPeriodCloseBatch item : items) {
            WeightedAccrualScore derived = WeightedAccrualScores.newWeightedAccrualScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planWeightedAccrualScore(WeightedAccrualScore item) {
        return LegacyPeriodCloseBatchPolicies.normalizeLegacyPeriodCloseBatchCode(item.getCode());
    }
}
