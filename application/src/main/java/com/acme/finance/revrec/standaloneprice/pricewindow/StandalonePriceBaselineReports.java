package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StandalonePriceBaselineReports {
    private StandalonePriceBaselineReports() {}

    public static StandalonePriceBaselineReport buildStandalonePriceBaselineReport(String title, List<StandalonePriceBaseline> items, Clock clock) {
        Map<String, List<StandalonePriceBaseline>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StandalonePriceBaseline>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StandalonePriceBaseline> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StandalonePriceBaselineReport(title, totals, counts, clock.now());
    }
}
