package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultRenewalSummaryReports {
    private DefaultRenewalSummaryReports() {}

    public static DefaultRenewalSummaryReport buildDefaultRenewalSummaryReport(String title, List<DefaultRenewalSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultRenewalSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultRenewalSummaryReport(title, totals, counts, clock.now());
    }
}
