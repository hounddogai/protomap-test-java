package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientAmortizationClaimReports {
    private LenientAmortizationClaimReports() {}

    public static LenientAmortizationClaimReport buildLenientAmortizationClaimReport(String title, List<LenientAmortizationClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientAmortizationClaim item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientAmortizationClaimReport(title, totals, counts, clock.now());
    }
}
