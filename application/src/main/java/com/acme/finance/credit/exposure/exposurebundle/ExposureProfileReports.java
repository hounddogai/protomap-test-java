package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ExposureProfileReports {
    private ExposureProfileReports() {}

    public static ExposureProfileReport buildExposureProfileReport(String title, List<ExposureProfile> items, Clock clock) {
        Map<String, List<ExposureProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ExposureProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ExposureProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ExposureProfileReport(title, totals, counts, clock.now());
    }
}
