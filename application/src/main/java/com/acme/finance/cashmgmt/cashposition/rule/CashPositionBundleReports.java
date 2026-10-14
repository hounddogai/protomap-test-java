package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionBundleReports {
    private CashPositionBundleReports() {}

    public static CashPositionBundleReport buildCashPositionBundleReport(String title, List<CashPositionBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionBundleReport(title, totals, counts, clock.now());
    }
}
