package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavAdjustmentReports {
    private NavAdjustmentReports() {}

    public static NavAdjustmentReport buildNavAdjustmentReport(String title, List<NavAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavAdjustmentReport(title, totals, counts, clock.now());
    }
}
