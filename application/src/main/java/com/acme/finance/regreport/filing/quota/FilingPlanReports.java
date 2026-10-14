package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FilingPlanReports {
    private FilingPlanReports() {}

    public static FilingPlanReport buildFilingPlanReport(String title, List<FilingPlan> items, Clock clock) {
        Map<String, List<FilingPlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FilingPlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FilingPlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FilingPlanReport(title, totals, counts, clock.now());
    }
}
