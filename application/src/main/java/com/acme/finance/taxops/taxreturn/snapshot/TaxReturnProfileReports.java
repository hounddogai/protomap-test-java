package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnProfileReports {
    private TaxReturnProfileReports() {}

    public static TaxReturnProfileReport buildTaxReturnProfileReport(String title, List<TaxReturnProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnProfileReport(title, totals, counts, clock.now());
    }
}
