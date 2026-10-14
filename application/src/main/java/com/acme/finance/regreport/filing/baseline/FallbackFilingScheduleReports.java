package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackFilingScheduleReports {
    private FallbackFilingScheduleReports() {}

    public static FallbackFilingScheduleReport buildFallbackFilingScheduleReport(String title, List<FallbackFilingSchedule> items, Clock clock) {
        Map<String, List<FallbackFilingSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackFilingSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackFilingSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackFilingScheduleReport(title, totals, counts, clock.now());
    }
}
