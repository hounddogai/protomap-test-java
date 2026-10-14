package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalDriverExceptionReports {
    private GlobalDriverExceptionReports() {}

    public static GlobalDriverExceptionReport buildGlobalDriverExceptionReport(String title, List<GlobalDriverException> items, Clock clock) {
        Map<String, List<GlobalDriverException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalDriverException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalDriverException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalDriverExceptionReport(title, totals, counts, clock.now());
    }
}
