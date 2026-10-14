package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyExposureThresholdReports {
    private LegacyExposureThresholdReports() {}

    public static LegacyExposureThresholdReport buildLegacyExposureThresholdReport(String title, List<LegacyExposureThreshold> items, Clock clock) {
        Map<String, List<LegacyExposureThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyExposureThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyExposureThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyExposureThresholdReport(title, totals, counts, clock.now());
    }
}
