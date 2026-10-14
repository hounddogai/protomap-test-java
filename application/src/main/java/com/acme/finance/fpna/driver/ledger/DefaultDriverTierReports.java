package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultDriverTierReports {
    private DefaultDriverTierReports() {}

    public static DefaultDriverTierReport buildDefaultDriverTierReport(String title, List<DefaultDriverTier> items, Clock clock) {
        Map<String, List<DefaultDriverTier>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultDriverTier>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultDriverTier> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultDriverTierReport(title, totals, counts, clock.now());
    }
}
