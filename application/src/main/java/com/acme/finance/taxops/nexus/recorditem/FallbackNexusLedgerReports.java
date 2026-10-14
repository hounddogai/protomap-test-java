package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackNexusLedgerReports {
    private FallbackNexusLedgerReports() {}

    public static FallbackNexusLedgerReport buildFallbackNexusLedgerReport(String title, List<FallbackNexusLedger> items, Clock clock) {
        Map<String, List<FallbackNexusLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackNexusLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackNexusLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackNexusLedgerReport(title, totals, counts, clock.now());
    }
}
