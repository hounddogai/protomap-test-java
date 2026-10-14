package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedJournalPreferenceReports {
    private WeightedJournalPreferenceReports() {}

    public static WeightedJournalPreferenceReport buildWeightedJournalPreferenceReport(String title, List<WeightedJournalPreference> items, Clock clock) {
        Map<String, List<WeightedJournalPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedJournalPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedJournalPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedJournalPreferenceReport(title, totals, counts, clock.now());
    }
}
