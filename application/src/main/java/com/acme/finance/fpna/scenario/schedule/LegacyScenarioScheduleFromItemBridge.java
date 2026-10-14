package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.fpna.planversion.item.ManualPlanVersionReservationPolicies;
import com.acme.finance.fpna.planversion.item.PlanVersionItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyScenarioScheduleFromItemBridge {
    private LegacyScenarioScheduleFromItemBridge() {}

    public static Map<String, Double> summarizePlanVersionItemsForSchedule(List<PlanVersionItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyScenarioSchedule> deriveLegacyScenarioSchedulesFromItem(List<PlanVersionItem> items) {
        List<LegacyScenarioSchedule> out = new ArrayList<>();
        for (PlanVersionItem item : items) {
            LegacyScenarioSchedule derived = LegacyScenarioSchedules.newLegacyScenarioSchedule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeLegacyScenarioSchedule(LegacyScenarioSchedule item) {
        return ManualPlanVersionReservationPolicies.manualPlanVersionReservationBucket(item.weightedVolume());
    }
}
