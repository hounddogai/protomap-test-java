package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingConsolidationAgreementReports {
    private PendingConsolidationAgreementReports() {}

    public static PendingConsolidationAgreementReport buildPendingConsolidationAgreementReport(String title, List<PendingConsolidationAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingConsolidationAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingConsolidationAgreementReport(title, totals, counts, clock.now());
    }
}
