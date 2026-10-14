package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationCheckpoint;
import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SchedulePlanFromCheckpointBridge {
    private SchedulePlanFromCheckpointBridge() {}

    public static Map<String, Double> summarizePerformanceObligationCheckpointsForPlan(List<PerformanceObligationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SchedulePlan> deriveSchedulePlansFromCheckpoint(List<PerformanceObligationCheckpoint> items) {
        List<SchedulePlan> out = new ArrayList<>();
        for (PerformanceObligationCheckpoint item : items) {
            SchedulePlan derived = SchedulePlans.newSchedulePlan(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveSchedulePlan(SchedulePlan item) {
        return PerformanceObligationPreferencePolicies.normalizePerformanceObligationPreferenceCode(item.getCode());
    }
}
