package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackBankStatementDraftReports {
    private FallbackBankStatementDraftReports() {}

    public static FallbackBankStatementDraftReport buildFallbackBankStatementDraftReport(String title, List<FallbackBankStatementDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackBankStatementDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackBankStatementDraftReport(title, totals, counts, clock.now());
    }
}
