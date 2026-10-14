package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalValidationSegmentReports {
    private RegionalValidationSegmentReports() {}

    public static RegionalValidationSegmentReport buildRegionalValidationSegmentReport(String title, List<RegionalValidationSegment> items, Clock clock) {
        Map<String, List<RegionalValidationSegment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalValidationSegment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalValidationSegment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalValidationSegmentReport(title, totals, counts, clock.now());
    }
}
