package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryAllocationExceptionReports {
    private PrimaryAllocationExceptionReports() {}

    public static PrimaryAllocationExceptionReport buildPrimaryAllocationExceptionReport(String title, List<PrimaryAllocationException> items, Clock clock) {
        Map<String, List<PrimaryAllocationException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryAllocationException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryAllocationException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryAllocationExceptionReport(title, totals, counts, clock.now());
    }
}
