package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualCapitalCallMappingReports {
    private ManualCapitalCallMappingReports() {}

    public static ManualCapitalCallMappingReport buildManualCapitalCallMappingReport(String title, List<ManualCapitalCallMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualCapitalCallMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualCapitalCallMappingReport(title, totals, counts, clock.now());
    }
}
