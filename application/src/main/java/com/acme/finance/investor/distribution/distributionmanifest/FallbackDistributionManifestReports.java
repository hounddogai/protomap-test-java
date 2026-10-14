package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackDistributionManifestReports {
    private FallbackDistributionManifestReports() {}

    public static FallbackDistributionManifestReport buildFallbackDistributionManifestReport(String title, List<FallbackDistributionManifest> items, Clock clock) {
        Map<String, List<FallbackDistributionManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackDistributionManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackDistributionManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackDistributionManifestReport(title, totals, counts, clock.now());
    }
}
