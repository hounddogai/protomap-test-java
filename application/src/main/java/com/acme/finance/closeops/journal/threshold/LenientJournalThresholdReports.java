package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientJournalThresholdReports {
    private LenientJournalThresholdReports() {}

    public static LenientJournalThresholdReport buildLenientJournalThresholdReport(String title, List<LenientJournalThreshold> items, Clock clock) {
        Map<String, List<LenientJournalThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientJournalThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientJournalThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientJournalThresholdReport(title, totals, counts, clock.now());
    }
}
