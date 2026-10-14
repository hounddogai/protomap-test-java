package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingConsolidationClaimReports {
    private PendingConsolidationClaimReports() {}

    public static PendingConsolidationClaimReport buildPendingConsolidationClaimReport(String title, List<PendingConsolidationClaim> items, Clock clock) {
        Map<String, List<PendingConsolidationClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingConsolidationClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingConsolidationClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingConsolidationClaimReport(title, totals, counts, clock.now());
    }
}
