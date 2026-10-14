package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.revrec.schedule.threshold.ScheduleMilestone;
import com.acme.finance.revrec.schedule.threshold.ScheduleThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleBudgetFromMilestoneBridge {
    private ScheduleBudgetFromMilestoneBridge() {}

    public static Map<String, Double> summarizeScheduleMilestonesForBudget(List<ScheduleMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleBudget> deriveScheduleBudgetsFromMilestone(List<ScheduleMilestone> items) {
        List<ScheduleBudget> out = new ArrayList<>();
        for (ScheduleMilestone item : items) {
            ScheduleBudget derived = ScheduleBudgets.newScheduleBudget(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateScheduleBudget(ScheduleBudget item) {
        return ScheduleThresholdPolicies.classifyScheduleThreshold(item.netValue());
    }
}
