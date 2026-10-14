package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyTaxLotSegmentReports {
    private LegacyTaxLotSegmentReports() {}

    public static LegacyTaxLotSegmentReport buildLegacyTaxLotSegmentReport(String title, List<LegacyTaxLotSegment> items, Clock clock) {
        Map<String, List<LegacyTaxLotSegment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyTaxLotSegment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyTaxLotSegment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyTaxLotSegmentReport(title, totals, counts, clock.now());
    }
}
