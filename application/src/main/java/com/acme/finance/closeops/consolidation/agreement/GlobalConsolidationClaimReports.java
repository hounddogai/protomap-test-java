package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalConsolidationClaimReports {
    private GlobalConsolidationClaimReports() {}

    public static GlobalConsolidationClaimReport buildGlobalConsolidationClaimReport(String title, List<GlobalConsolidationClaim> items, Clock clock) {
        Map<String, List<GlobalConsolidationClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalConsolidationClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalConsolidationClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalConsolidationClaimReport(title, totals, counts, clock.now());
    }
}
