package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultJournalBundleReports {
    private DefaultJournalBundleReports() {}

    public static DefaultJournalBundleReport buildDefaultJournalBundleReport(String title, List<DefaultJournalBundle> items, Clock clock) {
        Map<String, List<DefaultJournalBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultJournalBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultJournalBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultJournalBundleReport(title, totals, counts, clock.now());
    }
}
