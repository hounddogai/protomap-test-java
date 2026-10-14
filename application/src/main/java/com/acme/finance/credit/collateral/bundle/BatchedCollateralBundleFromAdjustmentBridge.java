package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.credit.rating.request.BatchedRatingAdjustment;
import com.acme.finance.credit.rating.request.BatchedRatingAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCollateralBundleFromAdjustmentBridge {
    private BatchedCollateralBundleFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeBatchedRatingAdjustmentsForBundle(List<BatchedRatingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRatingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCollateralBundle> deriveBatchedCollateralBundlesFromAdjustment(List<BatchedRatingAdjustment> items) {
        List<BatchedCollateralBundle> out = new ArrayList<>();
        for (BatchedRatingAdjustment item : items) {
            BatchedCollateralBundle derived = BatchedCollateralBundles.newBatchedCollateralBundle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planBatchedCollateralBundle(BatchedCollateralBundle item) {
        return BatchedRatingAdjustmentPolicies.classifyBatchedRatingAdjustment(item.measuredValue());
    }
}
