package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictStandalonePriceVarianceReports {
    private StrictStandalonePriceVarianceReports() {}

    public static StrictStandalonePriceVarianceReport buildStrictStandalonePriceVarianceReport(String title, List<StrictStandalonePriceVariance> items, Clock clock) {
        Map<String, List<StrictStandalonePriceVariance>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictStandalonePriceVariance>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictStandalonePriceVariance> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictStandalonePriceVarianceReport(title, totals, counts, clock.now());
    }
}
