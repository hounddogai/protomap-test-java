package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCapitalCallMappingReports {
    private StrictCapitalCallMappingReports() {}

    public static StrictCapitalCallMappingReport buildStrictCapitalCallMappingReport(String title, List<StrictCapitalCallMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictCapitalCallMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictCapitalCallMappingReport(title, totals, counts, clock.now());
    }
}
