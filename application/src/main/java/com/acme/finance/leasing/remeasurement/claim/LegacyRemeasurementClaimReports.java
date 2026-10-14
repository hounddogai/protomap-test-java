package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyRemeasurementClaimReports {
    private LegacyRemeasurementClaimReports() {}

    public static LegacyRemeasurementClaimReport buildLegacyRemeasurementClaimReport(String title, List<LegacyRemeasurementClaim> items, Clock clock) {
        Map<String, List<LegacyRemeasurementClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyRemeasurementClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyRemeasurementClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyRemeasurementClaimReport(title, totals, counts, clock.now());
    }
}
