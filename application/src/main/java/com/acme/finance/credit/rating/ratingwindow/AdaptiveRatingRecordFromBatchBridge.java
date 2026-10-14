package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.credit.collateral.batch.RollingCollateralBatch;
import com.acme.finance.credit.collateral.batch.RollingCollateralBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveRatingRecordFromBatchBridge {
    private AdaptiveRatingRecordFromBatchBridge() {}

    public static Map<String, Double> summarizeRollingCollateralBatchesForRecord(List<RollingCollateralBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingCollateralBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveRatingRecord> deriveAdaptiveRatingRecordsFromBatch(List<RollingCollateralBatch> items) {
        List<AdaptiveRatingRecord> out = new ArrayList<>();
        for (RollingCollateralBatch item : items) {
            AdaptiveRatingRecord derived = AdaptiveRatingRecords.newAdaptiveRatingRecord(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeAdaptiveRatingRecord(AdaptiveRatingRecord item) {
        return RollingCollateralBatchPolicies.rollingCollateralBatchWeight(6, true);
    }
}
