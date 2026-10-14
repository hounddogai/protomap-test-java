package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCapitalCallDraftReports {
    private PendingCapitalCallDraftReports() {}

    public static PendingCapitalCallDraftReport buildPendingCapitalCallDraftReport(String title, List<PendingCapitalCallDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingCapitalCallDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingCapitalCallDraftReport(title, totals, counts, clock.now());
    }
}
