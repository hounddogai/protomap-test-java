package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAmortizationProfileReports {
    private RegionalAmortizationProfileReports() {}

    public static RegionalAmortizationProfileReport buildRegionalAmortizationProfileReport(String title, List<RegionalAmortizationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAmortizationProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAmortizationProfileReport(title, totals, counts, clock.now());
    }
}
