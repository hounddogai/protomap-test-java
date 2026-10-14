package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackAllocationForecastReports {
    private FallbackAllocationForecastReports() {}

    public static FallbackAllocationForecastReport buildFallbackAllocationForecastReport(String title, List<FallbackAllocationForecast> items, Clock clock) {
        Map<String, List<FallbackAllocationForecast>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackAllocationForecast>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackAllocationForecast> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackAllocationForecastReport(title, totals, counts, clock.now());
    }
}
