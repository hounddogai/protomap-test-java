package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationDraftReports {
    private AmortizationDraftReports() {}

    public static AmortizationDraftReport buildAmortizationDraftReport(String title, List<AmortizationDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationDraftReport(title, totals, counts, clock.now());
    }
}
