package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedStandalonePriceTemplateReports {
    private CappedStandalonePriceTemplateReports() {}

    public static CappedStandalonePriceTemplateReport buildCappedStandalonePriceTemplateReport(String title, List<CappedStandalonePriceTemplate> items, Clock clock) {
        Map<String, List<CappedStandalonePriceTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedStandalonePriceTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedStandalonePriceTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedStandalonePriceTemplateReport(title, totals, counts, clock.now());
    }
}
