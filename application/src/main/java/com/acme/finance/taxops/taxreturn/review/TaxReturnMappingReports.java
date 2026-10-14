package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxReturnMappingReports {
    private TaxReturnMappingReports() {}

    public static TaxReturnMappingReport buildTaxReturnMappingReport(String title, List<TaxReturnMapping> items, Clock clock) {
        Map<String, List<TaxReturnMapping>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxReturnMapping>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxReturnMapping> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxReturnMappingReport(title, totals, counts, clock.now());
    }
}
