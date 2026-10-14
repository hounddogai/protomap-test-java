package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalStandalonePriceVarianceReports {
    private GlobalStandalonePriceVarianceReports() {}

    public static GlobalStandalonePriceVarianceReport buildGlobalStandalonePriceVarianceReport(String title, List<GlobalStandalonePriceVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalStandalonePriceVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalStandalonePriceVarianceReport(title, totals, counts, clock.now());
    }
}
