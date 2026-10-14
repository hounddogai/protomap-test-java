package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedExposureRecordReports {
    private CappedExposureRecordReports() {}

    public static CappedExposureRecordReport buildCappedExposureRecordReport(String title, List<CappedExposureRecord> items, Clock clock) {
        Map<String, List<CappedExposureRecord>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedExposureRecord>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedExposureRecord> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedExposureRecordReport(title, totals, counts, clock.now());
    }
}
