package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.credit.rating.request.BatchedRatingAdjustment;
import com.acme.finance.credit.rating.request.FallbackRatingBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyExposureVarianceFromAdjustmentBridge {
    private LegacyExposureVarianceFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeBatchedRatingAdjustmentsForVariance(List<BatchedRatingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRatingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyExposureVariance> deriveLegacyExposureVariancesFromAdjustment(List<BatchedRatingAdjustment> items) {
        List<LegacyExposureVariance> out = new ArrayList<>();
        for (BatchedRatingAdjustment item : items) {
            LegacyExposureVariance derived = LegacyExposureVariances.newLegacyExposureVariance(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleLegacyExposureVariance(LegacyExposureVariance item) {
        return FallbackRatingBaselinePolicies.normalizeFallbackRatingBaselineCode(item.getCode());
    }
}
