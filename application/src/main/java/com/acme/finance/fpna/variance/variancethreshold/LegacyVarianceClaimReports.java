package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyVarianceClaimReports {
    private LegacyVarianceClaimReports() {}

    public static LegacyVarianceClaimReport buildLegacyVarianceClaimReport(String title, List<LegacyVarianceClaim> items, Clock clock) {
        Map<String, List<LegacyVarianceClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyVarianceClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyVarianceClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyVarianceClaimReport(title, totals, counts, clock.now());
    }
}
