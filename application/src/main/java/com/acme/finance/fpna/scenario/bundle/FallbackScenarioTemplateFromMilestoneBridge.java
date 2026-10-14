package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.fpna.scenario.milestone.RollingScenarioMilestone;
import com.acme.finance.fpna.scenario.milestone.RollingScenarioMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackScenarioTemplateFromMilestoneBridge {
    private FallbackScenarioTemplateFromMilestoneBridge() {}

    public static Map<String, Double> summarizeRollingScenarioMilestonesForTemplate(List<RollingScenarioMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingScenarioMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackScenarioTemplate> deriveFallbackScenarioTemplatesFromMilestone(List<RollingScenarioMilestone> items) {
        List<FallbackScenarioTemplate> out = new ArrayList<>();
        for (RollingScenarioMilestone item : items) {
            FallbackScenarioTemplate derived = FallbackScenarioTemplates.newFallbackScenarioTemplate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleFallbackScenarioTemplate(FallbackScenarioTemplate item) {
        return RollingScenarioMilestonePolicies.rollingScenarioMilestoneWeight(5, true);
    }
}
