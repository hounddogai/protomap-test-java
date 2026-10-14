package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictStatutoryReturnLedgerReports {
    private StrictStatutoryReturnLedgerReports() {}

    public static StrictStatutoryReturnLedgerReport buildStrictStatutoryReturnLedgerReport(String title, List<StrictStatutoryReturnLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictStatutoryReturnLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictStatutoryReturnLedgerReport(title, totals, counts, clock.now());
    }
}
