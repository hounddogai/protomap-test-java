package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingPerformanceObligationAgreementReports {
    private PendingPerformanceObligationAgreementReports() {}

    public static PendingPerformanceObligationAgreementReport buildPendingPerformanceObligationAgreementReport(String title, List<PendingPerformanceObligationAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingPerformanceObligationAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingPerformanceObligationAgreementReport(title, totals, counts, clock.now());
    }
}
