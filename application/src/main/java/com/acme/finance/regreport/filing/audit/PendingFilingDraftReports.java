package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingFilingDraftReports {
    private PendingFilingDraftReports() {}

    public static PendingFilingDraftReport buildPendingFilingDraftReport(String title, List<PendingFilingDraft> items, Clock clock) {
        Map<String, List<PendingFilingDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingFilingDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingFilingDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingFilingDraftReport(title, totals, counts, clock.now());
    }
}
