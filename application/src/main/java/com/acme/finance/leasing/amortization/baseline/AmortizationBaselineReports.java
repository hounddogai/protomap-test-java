package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AmortizationBaselineReports {
    private AmortizationBaselineReports() {}

    public static AmortizationBaselineReport buildAmortizationBaselineReport(String title, List<AmortizationBaseline> items, Clock clock) {
        Map<String, List<AmortizationBaseline>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AmortizationBaseline>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AmortizationBaseline> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AmortizationBaselineReport(title, totals, counts, clock.now());
    }
}
