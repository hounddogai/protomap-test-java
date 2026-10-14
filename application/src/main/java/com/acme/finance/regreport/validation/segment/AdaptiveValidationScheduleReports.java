package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveValidationScheduleReports {
    private AdaptiveValidationScheduleReports() {}

    public static AdaptiveValidationScheduleReport buildAdaptiveValidationScheduleReport(String title, List<AdaptiveValidationSchedule> items, Clock clock) {
        Map<String, List<AdaptiveValidationSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveValidationSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveValidationSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveValidationScheduleReport(title, totals, counts, clock.now());
    }
}
