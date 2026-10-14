package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyAmortizationPolicyReports {
    private LegacyAmortizationPolicyReports() {}

    public static LegacyAmortizationPolicyReport buildLegacyAmortizationPolicyReport(String title, List<LegacyAmortizationPolicy> items, Clock clock) {
        Map<String, List<LegacyAmortizationPolicy>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyAmortizationPolicy>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyAmortizationPolicy> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyAmortizationPolicyReport(title, totals, counts, clock.now());
    }
}
