package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedStandalonePriceClaimReports {
    private CappedStandalonePriceClaimReports() {}

    public static CappedStandalonePriceClaimReport buildCappedStandalonePriceClaimReport(String title, List<CappedStandalonePriceClaim> items, Clock clock) {
        Map<String, List<CappedStandalonePriceClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedStandalonePriceClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedStandalonePriceClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedStandalonePriceClaimReport(title, totals, counts, clock.now());
    }
}
