package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerformanceObligationLedgerReports {
    private PerformanceObligationLedgerReports() {}

    public static PerformanceObligationLedgerReport buildPerformanceObligationLedgerReport(String title, List<PerformanceObligationLedger> items, Clock clock) {
        Map<String, List<PerformanceObligationLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PerformanceObligationLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PerformanceObligationLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PerformanceObligationLedgerReport(title, totals, counts, clock.now());
    }
}
