package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDeferralRollupReports {
    private TieredDeferralRollupReports() {}

    public static TieredDeferralRollupReport buildTieredDeferralRollupReport(String title, List<TieredDeferralRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredDeferralRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredDeferralRollupReport(title, totals, counts, clock.now());
    }
}
