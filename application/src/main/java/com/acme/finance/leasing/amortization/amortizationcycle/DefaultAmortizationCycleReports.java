package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultAmortizationCycleReports {
    private DefaultAmortizationCycleReports() {}

    public static DefaultAmortizationCycleReport buildDefaultAmortizationCycleReport(String title, List<DefaultAmortizationCycle> items, Clock clock) {
        Map<String, List<DefaultAmortizationCycle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultAmortizationCycle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultAmortizationCycle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultAmortizationCycleReport(title, totals, counts, clock.now());
    }
}
