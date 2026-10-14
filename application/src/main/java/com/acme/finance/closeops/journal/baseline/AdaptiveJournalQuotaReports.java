package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveJournalQuotaReports {
    private AdaptiveJournalQuotaReports() {}

    public static AdaptiveJournalQuotaReport buildAdaptiveJournalQuotaReport(String title, List<AdaptiveJournalQuota> items, Clock clock) {
        Map<String, List<AdaptiveJournalQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveJournalQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveJournalQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveJournalQuotaReport(title, totals, counts, clock.now());
    }
}
