package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralExceptionReports {
    private DeferralExceptionReports() {}

    public static DeferralExceptionReport buildDeferralExceptionReport(String title, List<DeferralException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DeferralException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DeferralExceptionReport(title, totals, counts, clock.now());
    }
}
