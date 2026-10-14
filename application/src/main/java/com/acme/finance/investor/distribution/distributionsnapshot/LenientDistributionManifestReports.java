package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientDistributionManifestReports {
    private LenientDistributionManifestReports() {}

    public static LenientDistributionManifestReport buildLenientDistributionManifestReport(String title, List<LenientDistributionManifest> items, Clock clock) {
        Map<String, List<LenientDistributionManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientDistributionManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientDistributionManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientDistributionManifestReport(title, totals, counts, clock.now());
    }
}
