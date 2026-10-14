package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryNavDraftReports {
    private PrimaryNavDraftReports() {}

    public static PrimaryNavDraftReport buildPrimaryNavDraftReport(String title, List<PrimaryNavDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryNavDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryNavDraftReport(title, totals, counts, clock.now());
    }
}
