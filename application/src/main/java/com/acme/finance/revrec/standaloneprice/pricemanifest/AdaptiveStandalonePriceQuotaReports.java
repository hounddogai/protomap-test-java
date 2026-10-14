package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveStandalonePriceQuotaReports {
    private AdaptiveStandalonePriceQuotaReports() {}

    public static AdaptiveStandalonePriceQuotaReport buildAdaptiveStandalonePriceQuotaReport(String title, List<AdaptiveStandalonePriceQuota> items, Clock clock) {
        Map<String, List<AdaptiveStandalonePriceQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveStandalonePriceQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveStandalonePriceQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveStandalonePriceQuotaReport(title, totals, counts, clock.now());
    }
}
