package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.revrec.schedule.batch.ScheduleOverride;
import com.acme.finance.revrec.schedule.batch.ScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleVarianceFromOverrideBridge {
    private ScheduleVarianceFromOverrideBridge() {}

    public static Map<String, Double> summarizeScheduleOverridesForVariance(List<ScheduleOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleVariance> deriveScheduleVariancesFromOverride(List<ScheduleOverride> items) {
        List<ScheduleVariance> out = new ArrayList<>();
        for (ScheduleOverride item : items) {
            ScheduleVariance derived = ScheduleVariances.newScheduleVariance(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreScheduleVariance(ScheduleVariance item) {
        return ScheduleOverridePolicies.scheduleOverrideBucket(item.netLoad());
    }
}
