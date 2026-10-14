package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalReconciliationSummaryReports {
    private GlobalReconciliationSummaryReports() {}

    public static GlobalReconciliationSummaryReport buildGlobalReconciliationSummaryReport(String title, List<GlobalReconciliationSummary> items, Clock clock) {
        Map<String, List<GlobalReconciliationSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalReconciliationSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalReconciliationSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalReconciliationSummaryReport(title, totals, counts, clock.now());
    }
}
