package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCovenantRecordReports {
    private LegacyCovenantRecordReports() {}

    public static LegacyCovenantRecordReport buildLegacyCovenantRecordReport(String title, List<LegacyCovenantRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyCovenantRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyCovenantRecordReport(title, totals, counts, clock.now());
    }
}
