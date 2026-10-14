package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ForecastExceptionReports {
    private ForecastExceptionReports() {}

    public static ForecastExceptionReport buildForecastExceptionReport(String title, List<ForecastException> items, Clock clock) {
        Map<String, List<ForecastException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ForecastException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ForecastException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ForecastExceptionReport(title, totals, counts, clock.now());
    }
}
