package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.fpna.driver.snapshot.AdaptiveDriverSnapshotPolicies;
import com.acme.finance.fpna.driver.snapshot.GlobalDriverMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPlanVersionForecastFromMilestoneBridge {
    private ManualPlanVersionForecastFromMilestoneBridge() {}

    public static Map<String, Double> summarizeGlobalDriverMilestonesForForecast(List<GlobalDriverMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalDriverMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPlanVersionForecast> deriveManualPlanVersionForecastsFromMilestone(List<GlobalDriverMilestone> items) {
        List<ManualPlanVersionForecast> out = new ArrayList<>();
        for (GlobalDriverMilestone item : items) {
            ManualPlanVersionForecast derived = ManualPlanVersionForecasts.newManualPlanVersionForecast(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyManualPlanVersionForecast(ManualPlanVersionForecast item) {
        return AdaptiveDriverSnapshotPolicies.classifyAdaptiveDriverSnapshot(item.effectiveValue());
    }
}
