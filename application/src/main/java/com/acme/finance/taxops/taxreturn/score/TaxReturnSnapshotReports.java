package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxReturnSnapshotReports {
    private TaxReturnSnapshotReports() {}

    public static TaxReturnSnapshotReport buildTaxReturnSnapshotReport(String title, List<TaxReturnSnapshot> items, Clock clock) {
        Map<String, List<TaxReturnSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxReturnSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxReturnSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxReturnSnapshotReport(title, totals, counts, clock.now());
    }
}
