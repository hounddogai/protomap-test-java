package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxReturnGroupReports {
    private TaxReturnGroupReports() {}

    public static TaxReturnGroupReport buildTaxReturnGroupReport(String title, List<TaxReturnGroup> items, Clock clock) {
        Map<String, List<TaxReturnGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxReturnGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxReturnGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxReturnGroupReport(title, totals, counts, clock.now());
    }
}
