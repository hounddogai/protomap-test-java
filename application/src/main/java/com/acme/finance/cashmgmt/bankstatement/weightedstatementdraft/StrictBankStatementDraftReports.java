package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBankStatementDraftReports {
    private StrictBankStatementDraftReports() {}

    public static StrictBankStatementDraftReport buildStrictBankStatementDraftReport(String title, List<StrictBankStatementDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictBankStatementDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictBankStatementDraftReport(title, totals, counts, clock.now());
    }
}
