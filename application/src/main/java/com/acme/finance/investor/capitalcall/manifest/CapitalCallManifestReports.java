package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallManifestReports {
    private CapitalCallManifestReports() {}

    public static CapitalCallManifestReport buildCapitalCallManifestReport(String title, List<CapitalCallManifest> items, Clock clock) {
        Map<String, List<CapitalCallManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallManifestReport(title, totals, counts, clock.now());
    }
}
