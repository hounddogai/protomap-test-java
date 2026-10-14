package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationOverride;
import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleOverrideFromOverrideBridge {
    private ScheduleOverrideFromOverrideBridge() {}

    public static Map<String, Double> summarizePerformanceObligationOverridesForOverride(List<PerformanceObligationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleOverride> deriveScheduleOverridesFromOverride(List<PerformanceObligationOverride> items) {
        List<ScheduleOverride> out = new ArrayList<>();
        for (PerformanceObligationOverride item : items) {
            ScheduleOverride derived = ScheduleOverrides.newScheduleOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateScheduleOverride(ScheduleOverride item) {
        return PerformanceObligationOverridePolicies.performanceObligationOverrideBucket(item.effectiveTotal());
    }
}
