package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredAmortizationClaimReports {
    private TieredAmortizationClaimReports() {}

    public static TieredAmortizationClaimReport buildTieredAmortizationClaimReport(String title, List<TieredAmortizationClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredAmortizationClaim item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredAmortizationClaimReport(title, totals, counts, clock.now());
    }
}
