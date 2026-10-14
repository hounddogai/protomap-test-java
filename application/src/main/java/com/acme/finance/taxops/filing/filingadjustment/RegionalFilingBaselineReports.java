package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalFilingBaselineReports {
    private RegionalFilingBaselineReports() {}

    public static RegionalFilingBaselineReport buildRegionalFilingBaselineReport(String title, List<RegionalFilingBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalFilingBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalFilingBaselineReport(title, totals, counts, clock.now());
    }
}
