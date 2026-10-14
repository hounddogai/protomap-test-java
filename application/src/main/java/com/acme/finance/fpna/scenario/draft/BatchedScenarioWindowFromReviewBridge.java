package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.fpna.variance.variancebundle.RegionalVarianceReview;
import com.acme.finance.fpna.variance.variancebundle.WeightedVarianceBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedScenarioWindowFromReviewBridge {
    private BatchedScenarioWindowFromReviewBridge() {}

    public static Map<String, Double> summarizeRegionalVarianceReviewsForWindow(List<RegionalVarianceReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVarianceReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedScenarioWindow> deriveBatchedScenarioWindowsFromReview(List<RegionalVarianceReview> items) {
        List<BatchedScenarioWindow> out = new ArrayList<>();
        for (RegionalVarianceReview item : items) {
            BatchedScenarioWindow derived = BatchedScenarioWindows.newBatchedScenarioWindow(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveBatchedScenarioWindow(BatchedScenarioWindow item) {
        return WeightedVarianceBundlePolicies.weightedVarianceBundleBucket(item.measuredValue());
    }
}
