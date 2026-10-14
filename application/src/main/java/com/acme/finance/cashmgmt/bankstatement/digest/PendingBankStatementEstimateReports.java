package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingBankStatementEstimateReports {
    private PendingBankStatementEstimateReports() {}

    public static PendingBankStatementEstimateReport buildPendingBankStatementEstimateReport(String title, List<PendingBankStatementEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingBankStatementEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingBankStatementEstimateReport(title, totals, counts, clock.now());
    }
}
