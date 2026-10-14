package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.fpna.scenario.forecast.ScenarioForecast;
import com.acme.finance.fpna.scenario.forecast.ScenarioForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPlanVersionThresholdFromForecastBridge {
    private GlobalPlanVersionThresholdFromForecastBridge() {}

    public static Map<String, Double> summarizeScenarioForecastsForThreshold(List<ScenarioForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPlanVersionThreshold> deriveGlobalPlanVersionThresholdsFromForecast(List<ScenarioForecast> items) {
        List<GlobalPlanVersionThreshold> out = new ArrayList<>();
        for (ScenarioForecast item : items) {
            GlobalPlanVersionThreshold derived = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankGlobalPlanVersionThreshold(GlobalPlanVersionThreshold item) {
        return ScenarioForecastPolicies.scenarioForecastBucket(item.adjustedExposure());
    }
}
