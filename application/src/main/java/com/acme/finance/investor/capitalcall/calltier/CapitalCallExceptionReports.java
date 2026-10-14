package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallExceptionReports {
    private CapitalCallExceptionReports() {}

    public static CapitalCallExceptionReport buildCapitalCallExceptionReport(String title, List<CapitalCallException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CapitalCallException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CapitalCallExceptionReport(title, totals, counts, clock.now());
    }
}
