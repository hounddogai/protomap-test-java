package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ExposureBundleReports {
    private ExposureBundleReports() {}

    public static ExposureBundleReport buildExposureBundleReport(String title, List<ExposureBundle> items, Clock clock) {
        Map<String, List<ExposureBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ExposureBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ExposureBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ExposureBundleReport(title, totals, counts, clock.now());
    }
}
