package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StandalonePriceOverrideReports {
    private StandalonePriceOverrideReports() {}

    public static StandalonePriceOverrideReport buildStandalonePriceOverrideReport(String title, List<StandalonePriceOverride> items, Clock clock) {
        Map<String, List<StandalonePriceOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StandalonePriceOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StandalonePriceOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StandalonePriceOverrideReport(title, totals, counts, clock.now());
    }
}
