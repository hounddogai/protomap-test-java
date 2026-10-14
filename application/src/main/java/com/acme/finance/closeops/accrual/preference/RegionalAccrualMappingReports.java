package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAccrualMappingReports {
    private RegionalAccrualMappingReports() {}

    public static RegionalAccrualMappingReport buildRegionalAccrualMappingReport(String title, List<RegionalAccrualMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAccrualMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAccrualMappingReport(title, totals, counts, clock.now());
    }
}
