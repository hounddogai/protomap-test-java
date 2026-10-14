package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingJournalClaimReports {
    private PendingJournalClaimReports() {}

    public static PendingJournalClaimReport buildPendingJournalClaimReport(String title, List<PendingJournalClaim> items, Clock clock) {
        Map<String, List<PendingJournalClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingJournalClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingJournalClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingJournalClaimReport(title, totals, counts, clock.now());
    }
}
