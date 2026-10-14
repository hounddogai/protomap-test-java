package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxLotSegmentReports {
    private TaxLotSegmentReports() {}

    public static TaxLotSegmentReport buildTaxLotSegmentReport(String title, List<TaxLotSegment> items, Clock clock) {
        Map<String, List<TaxLotSegment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxLotSegment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxLotSegment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxLotSegmentReport(title, totals, counts, clock.now());
    }
}
