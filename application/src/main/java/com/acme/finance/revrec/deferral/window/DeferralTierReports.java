package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralTierReports {
    private DeferralTierReports() {}

    public static DeferralTierReport buildDeferralTierReport(String title, List<DeferralTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DeferralTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DeferralTierReport(title, totals, counts, clock.now());
    }
}
