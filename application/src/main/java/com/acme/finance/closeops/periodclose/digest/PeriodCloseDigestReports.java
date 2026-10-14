package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseDigestReports {
    private PeriodCloseDigestReports() {}

    public static PeriodCloseDigestReport buildPeriodCloseDigestReport(String title, List<PeriodCloseDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseDigestReport(title, totals, counts, clock.now());
    }
}
