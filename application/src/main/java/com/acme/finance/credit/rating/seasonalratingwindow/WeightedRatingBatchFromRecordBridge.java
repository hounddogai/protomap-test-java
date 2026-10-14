package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.credit.covenant.recorditem.LegacyCovenantRecord;
import com.acme.finance.credit.covenant.recorditem.RollingCovenantCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedRatingBatchFromRecordBridge {
    private WeightedRatingBatchFromRecordBridge() {}

    public static Map<String, Double> summarizeLegacyCovenantRecordsForBatch(List<LegacyCovenantRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCovenantRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedRatingBatch> deriveWeightedRatingBatchesFromRecord(List<LegacyCovenantRecord> items) {
        List<WeightedRatingBatch> out = new ArrayList<>();
        for (LegacyCovenantRecord item : items) {
            WeightedRatingBatch derived = WeightedRatingBatches.newWeightedRatingBatch(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeWeightedRatingBatch(WeightedRatingBatch item) {
        return RollingCovenantCyclePolicies.classifyRollingCovenantCycle(item.effectiveVolume());
    }
}
