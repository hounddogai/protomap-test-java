package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryStandalonePriceTargetReports {
    private PrimaryStandalonePriceTargetReports() {}

    public static PrimaryStandalonePriceTargetReport buildPrimaryStandalonePriceTargetReport(String title, List<PrimaryStandalonePriceTarget> items, Clock clock) {
        Map<String, List<PrimaryStandalonePriceTarget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryStandalonePriceTarget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryStandalonePriceTarget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryStandalonePriceTargetReport(title, totals, counts, clock.now());
    }
}
