package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyJournalDraftReports {
    private LegacyJournalDraftReports() {}

    public static LegacyJournalDraftReport buildLegacyJournalDraftReport(String title, List<LegacyJournalDraft> items, Clock clock) {
        Map<String, List<LegacyJournalDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyJournalDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyJournalDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyJournalDraftReport(title, totals, counts, clock.now());
    }
}
