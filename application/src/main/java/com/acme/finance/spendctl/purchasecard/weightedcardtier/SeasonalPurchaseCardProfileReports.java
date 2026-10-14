package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPurchaseCardProfileReports {
    private SeasonalPurchaseCardProfileReports() {}

    public static SeasonalPurchaseCardProfileReport buildSeasonalPurchaseCardProfileReport(String title, List<SeasonalPurchaseCardProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalPurchaseCardProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalPurchaseCardProfileReport(title, totals, counts, clock.now());
    }
}
