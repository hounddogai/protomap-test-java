package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictPoolLedgerReports {
    private StrictPoolLedgerReports() {}

    public static StrictPoolLedgerReport buildStrictPoolLedgerReport(String title, List<StrictPoolLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictPoolLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictPoolLedgerReport(title, totals, counts, clock.now());
    }
}
