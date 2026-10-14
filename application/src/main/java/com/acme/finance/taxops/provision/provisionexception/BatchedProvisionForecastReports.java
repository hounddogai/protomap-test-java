package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedProvisionForecastReports {
    private BatchedProvisionForecastReports() {}

    public static BatchedProvisionForecastReport buildBatchedProvisionForecastReport(String title, List<BatchedProvisionForecast> items, Clock clock) {
        Map<String, List<BatchedProvisionForecast>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedProvisionForecast>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedProvisionForecast> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedProvisionForecastReport(title, totals, counts, clock.now());
    }
}
