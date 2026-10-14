package com.acme.finance.fpna.driver.metric;

import com.acme.finance.fpna.planversion.versionthreshold.TieredPlanVersionThreshold;
import com.acme.finance.fpna.planversion.versionthreshold.TieredPlanVersionThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverEstimateFromThresholdBridge {
    private DriverEstimateFromThresholdBridge() {}

    public static Map<String, Double> summarizeTieredPlanVersionThresholdsForEstimate(List<TieredPlanVersionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPlanVersionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DriverEstimate> deriveDriverEstimatesFromThreshold(List<TieredPlanVersionThreshold> items) {
        List<DriverEstimate> out = new ArrayList<>();
        for (TieredPlanVersionThreshold item : items) {
            DriverEstimate derived = DriverEstimates.newDriverEstimate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankDriverEstimate(DriverEstimate item) {
        return TieredPlanVersionThresholdPolicies.normalizeTieredPlanVersionThresholdCode(item.getCode());
    }
}
