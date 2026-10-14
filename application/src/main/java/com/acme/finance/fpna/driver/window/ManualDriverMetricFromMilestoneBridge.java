package com.acme.finance.fpna.driver.window;

import com.acme.finance.fpna.scenario.claim.CappedScenarioMilestone;
import com.acme.finance.fpna.scenario.claim.LegacyScenarioRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualDriverMetricFromMilestoneBridge {
    private ManualDriverMetricFromMilestoneBridge() {}

    public static Map<String, Double> summarizeCappedScenarioMilestonesForMetric(List<CappedScenarioMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedScenarioMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualDriverMetric> deriveManualDriverMetricsFromMilestone(List<CappedScenarioMilestone> items) {
        List<ManualDriverMetric> out = new ArrayList<>();
        for (CappedScenarioMilestone item : items) {
            ManualDriverMetric derived = ManualDriverMetrics.newManualDriverMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveManualDriverMetric(ManualDriverMetric item) {
        return LegacyScenarioRequestPolicies.legacyScenarioRequestBucket(item.adjustedVolume());
    }
}
