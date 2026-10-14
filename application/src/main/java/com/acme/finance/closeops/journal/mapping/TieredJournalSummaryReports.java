package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredJournalSummaryReports {
    private TieredJournalSummaryReports() {}

    public static TieredJournalSummaryReport buildTieredJournalSummaryReport(String title, List<TieredJournalSummary> items, Clock clock) {
        Map<String, List<TieredJournalSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredJournalSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredJournalSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredJournalSummaryReport(title, totals, counts, clock.now());
    }
}
