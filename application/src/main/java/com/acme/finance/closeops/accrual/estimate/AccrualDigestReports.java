package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualDigestReports {
    private AccrualDigestReports() {}

    public static AccrualDigestReport buildAccrualDigestReport(String title, List<AccrualDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualDigestReport(title, totals, counts, clock.now());
    }
}
