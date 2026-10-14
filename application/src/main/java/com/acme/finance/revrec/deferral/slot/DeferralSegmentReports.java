package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralSegmentReports {
    private DeferralSegmentReports() {}

    public static DeferralSegmentReport buildDeferralSegmentReport(String title, List<DeferralSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DeferralSegment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DeferralSegmentReport(title, totals, counts, clock.now());
    }
}
