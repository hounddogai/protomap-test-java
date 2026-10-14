package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AmortizationScheduleReports {
    private AmortizationScheduleReports() {}

    public static AmortizationScheduleReport buildAmortizationScheduleReport(String title, List<AmortizationSchedule> items, Clock clock) {
        Map<String, List<AmortizationSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AmortizationSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AmortizationSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AmortizationScheduleReport(title, totals, counts, clock.now());
    }
}
