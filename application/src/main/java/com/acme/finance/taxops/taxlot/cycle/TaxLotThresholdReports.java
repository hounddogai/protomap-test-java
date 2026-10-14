package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxLotThresholdReports {
    private TaxLotThresholdReports() {}

    public static TaxLotThresholdReport buildTaxLotThresholdReport(String title, List<TaxLotThreshold> items, Clock clock) {
        Map<String, List<TaxLotThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxLotThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxLotThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxLotThresholdReport(title, totals, counts, clock.now());
    }
}
