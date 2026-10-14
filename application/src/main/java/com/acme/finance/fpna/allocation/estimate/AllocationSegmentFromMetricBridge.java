package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.fpna.scenario.schedule.ScenarioMetric;
import com.acme.finance.fpna.scenario.schedule.ScenarioMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationSegmentFromMetricBridge {
    private AllocationSegmentFromMetricBridge() {}

    public static Map<String, Double> summarizeScenarioMetricsForSegment(List<ScenarioMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationSegment> deriveAllocationSegmentsFromMetric(List<ScenarioMetric> items) {
        List<AllocationSegment> out = new ArrayList<>();
        for (ScenarioMetric item : items) {
            AllocationSegment derived = AllocationSegments.newAllocationSegment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveAllocationSegment(AllocationSegment item) {
        return ScenarioMilestonePolicies.normalizeScenarioMilestoneCode(item.getCode());
    }
}
