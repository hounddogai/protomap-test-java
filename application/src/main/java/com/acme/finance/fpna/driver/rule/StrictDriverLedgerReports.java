package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDriverLedgerReports {
    private StrictDriverLedgerReports() {}

    public static StrictDriverLedgerReport buildStrictDriverLedgerReport(String title, List<StrictDriverLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictDriverLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictDriverLedgerReport(title, totals, counts, clock.now());
    }
}
