package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnSummaryReports {
    private TaxReturnSummaryReports() {}

    public static TaxReturnSummaryReport buildTaxReturnSummaryReport(String title, List<TaxReturnSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnSummaryReport(title, totals, counts, clock.now());
    }
}
