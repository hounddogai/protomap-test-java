package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.fpna.scenario.schedule.LegacyScenarioSchedule;
import com.acme.finance.fpna.scenario.schedule.ScenarioMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverMilestoneFromScheduleBridge {
    private DriverMilestoneFromScheduleBridge() {}

    public static Map<String, Double> summarizeLegacyScenarioSchedulesForMilestone(List<LegacyScenarioSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyScenarioSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DriverMilestone> deriveDriverMilestonesFromSchedule(List<LegacyScenarioSchedule> items) {
        List<DriverMilestone> out = new ArrayList<>();
        for (LegacyScenarioSchedule item : items) {
            DriverMilestone derived = DriverMilestones.newDriverMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreDriverMilestone(DriverMilestone item) {
        return ScenarioMetricPolicies.scenarioMetricBucket(item.projectedLoad());
    }
}
