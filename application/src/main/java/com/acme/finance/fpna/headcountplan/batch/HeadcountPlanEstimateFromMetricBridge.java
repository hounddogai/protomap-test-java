package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.fpna.scenario.schedule.ScenarioMetric;
import com.acme.finance.fpna.scenario.schedule.ScenarioMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanEstimateFromMetricBridge {
    private HeadcountPlanEstimateFromMetricBridge() {}

    public static Map<String, Double> summarizeScenarioMetricsForEstimate(List<ScenarioMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanEstimate> deriveHeadcountPlanEstimatesFromMetric(List<ScenarioMetric> items) {
        List<HeadcountPlanEstimate> out = new ArrayList<>();
        for (ScenarioMetric item : items) {
            HeadcountPlanEstimate derived = HeadcountPlanEstimates.newHeadcountPlanEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeHeadcountPlanEstimate(HeadcountPlanEstimate item) {
        return ScenarioMetricPolicies.scenarioMetricBucket(item.projectedLoad());
    }
}
