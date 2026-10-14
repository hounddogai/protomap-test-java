package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedExposureForecastReports {
    private CappedExposureForecastReports() {}

    public static CappedExposureForecastReport buildCappedExposureForecastReport(String title, List<CappedExposureForecast> items, Clock clock) {
        Map<String, List<CappedExposureForecast>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedExposureForecast>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedExposureForecast> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedExposureForecastReport(title, totals, counts, clock.now());
    }
}
