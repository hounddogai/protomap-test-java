package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ExposureGroupReports {
    private ExposureGroupReports() {}

    public static ExposureGroupReport buildExposureGroupReport(String title, List<ExposureGroup> items, Clock clock) {
        Map<String, List<ExposureGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ExposureGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ExposureGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ExposureGroupReport(title, totals, counts, clock.now());
    }
}
