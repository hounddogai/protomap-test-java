package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantRecordReports {
    private CovenantRecordReports() {}

    public static CovenantRecordReport buildCovenantRecordReport(String title, List<CovenantRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CovenantRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CovenantRecordReport(title, totals, counts, clock.now());
    }
}
