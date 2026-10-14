package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduledValidationPlanReports {
    private ScheduledValidationPlanReports() {}

    public static ScheduledValidationPlanReport buildScheduledValidationPlanReport(String title, List<ScheduledValidationPlan> items, Clock clock) {
        Map<String, List<ScheduledValidationPlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduledValidationPlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduledValidationPlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduledValidationPlanReport(title, totals, counts, clock.now());
    }
}
