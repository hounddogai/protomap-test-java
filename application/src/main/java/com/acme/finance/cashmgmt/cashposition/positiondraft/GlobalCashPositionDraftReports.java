package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCashPositionDraftReports {
    private GlobalCashPositionDraftReports() {}

    public static GlobalCashPositionDraftReport buildGlobalCashPositionDraftReport(String title, List<GlobalCashPositionDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalCashPositionDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalCashPositionDraftReport(title, totals, counts, clock.now());
    }
}
