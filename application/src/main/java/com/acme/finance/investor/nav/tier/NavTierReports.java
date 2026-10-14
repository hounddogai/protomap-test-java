package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavTierReports {
    private NavTierReports() {}

    public static NavTierReport buildNavTierReport(String title, List<NavTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavTierReport(title, totals, counts, clock.now());
    }
}
