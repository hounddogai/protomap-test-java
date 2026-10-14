package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictRemeasurementPlanReports {
    private StrictRemeasurementPlanReports() {}

    public static StrictRemeasurementPlanReport buildStrictRemeasurementPlanReport(String title, List<StrictRemeasurementPlan> items, Clock clock) {
        Map<String, List<StrictRemeasurementPlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictRemeasurementPlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictRemeasurementPlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictRemeasurementPlanReport(title, totals, counts, clock.now());
    }
}
