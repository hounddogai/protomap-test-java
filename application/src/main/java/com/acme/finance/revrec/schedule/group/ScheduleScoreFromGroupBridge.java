package com.acme.finance.revrec.schedule.group;

import com.acme.finance.revrec.performanceobligation.entry.PerformanceObligationGroup;
import com.acme.finance.revrec.performanceobligation.entry.PerformanceObligationGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleScoreFromGroupBridge {
    private ScheduleScoreFromGroupBridge() {}

    public static Map<String, Double> summarizePerformanceObligationGroupsForScore(List<PerformanceObligationGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleScore> deriveScheduleScoresFromGroup(List<PerformanceObligationGroup> items) {
        List<ScheduleScore> out = new ArrayList<>();
        for (PerformanceObligationGroup item : items) {
            ScheduleScore derived = ScheduleScores.newScheduleScore(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleScheduleScore(ScheduleScore item) {
        return PerformanceObligationGroupPolicies.classifyPerformanceObligationGroup(item.projectedLoad());
    }
}
