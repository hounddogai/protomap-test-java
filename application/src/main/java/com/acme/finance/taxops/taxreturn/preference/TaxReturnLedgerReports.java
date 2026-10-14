package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnLedgerReports {
    private TaxReturnLedgerReports() {}

    public static TaxReturnLedgerReport buildTaxReturnLedgerReport(String title, List<TaxReturnLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnLedgerReport(title, totals, counts, clock.now());
    }
}
