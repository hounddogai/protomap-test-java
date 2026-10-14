package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingAmortizationVarianceReports {
    private PendingAmortizationVarianceReports() {}

    public static PendingAmortizationVarianceReport buildPendingAmortizationVarianceReport(String title, List<PendingAmortizationVariance> items, Clock clock) {
        Map<String, List<PendingAmortizationVariance>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingAmortizationVariance>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingAmortizationVariance> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingAmortizationVarianceReport(title, totals, counts, clock.now());
    }
}
