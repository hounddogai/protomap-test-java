package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SeasonalWithholdingSnapshotReports {
    private SeasonalWithholdingSnapshotReports() {}

    public static SeasonalWithholdingSnapshotReport buildSeasonalWithholdingSnapshotReport(String title, List<SeasonalWithholdingSnapshot> items, Clock clock) {
        Map<String, List<SeasonalWithholdingSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SeasonalWithholdingSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SeasonalWithholdingSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SeasonalWithholdingSnapshotReport(title, totals, counts, clock.now());
    }
}
