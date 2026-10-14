package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyVarianceProfileReports {
    private LegacyVarianceProfileReports() {}

    public static LegacyVarianceProfileReport buildLegacyVarianceProfileReport(String title, List<LegacyVarianceProfile> items, Clock clock) {
        Map<String, List<LegacyVarianceProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyVarianceProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyVarianceProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyVarianceProfileReport(title, totals, counts, clock.now());
    }
}
