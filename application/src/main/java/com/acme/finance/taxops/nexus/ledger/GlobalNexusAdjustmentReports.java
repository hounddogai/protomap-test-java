package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalNexusAdjustmentReports {
    private GlobalNexusAdjustmentReports() {}

    public static GlobalNexusAdjustmentReport buildGlobalNexusAdjustmentReport(String title, List<GlobalNexusAdjustment> items, Clock clock) {
        Map<String, List<GlobalNexusAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalNexusAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalNexusAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalNexusAdjustmentReport(title, totals, counts, clock.now());
    }
}
