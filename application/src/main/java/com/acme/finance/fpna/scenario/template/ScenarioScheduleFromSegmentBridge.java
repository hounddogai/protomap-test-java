package com.acme.finance.fpna.scenario.template;

import com.acme.finance.fpna.planversion.reservation.PlanVersionPreferencePolicies;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioScheduleFromSegmentBridge {
    private ScenarioScheduleFromSegmentBridge() {}

    public static Map<String, Double> summarizePlanVersionSegmentsForSchedule(List<PlanVersionSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioSchedule> deriveScenarioSchedulesFromSegment(List<PlanVersionSegment> items) {
        List<ScenarioSchedule> out = new ArrayList<>();
        for (PlanVersionSegment item : items) {
            ScenarioSchedule derived = ScenarioSchedules.newScenarioSchedule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignScenarioSchedule(ScenarioSchedule item) {
        return PlanVersionPreferencePolicies.normalizePlanVersionPreferenceCode(item.getCode());
    }
}
