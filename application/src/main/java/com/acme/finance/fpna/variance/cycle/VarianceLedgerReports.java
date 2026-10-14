package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VarianceLedgerReports {
    private VarianceLedgerReports() {}

    public static VarianceLedgerReport buildVarianceLedgerReport(String title, List<VarianceLedger> items, Clock clock) {
        Map<String, List<VarianceLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VarianceLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VarianceLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VarianceLedgerReport(title, totals, counts, clock.now());
    }
}
