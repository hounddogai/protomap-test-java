package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCommitmentWindowReports {
    private PendingCommitmentWindowReports() {}

    public static PendingCommitmentWindowReport buildPendingCommitmentWindowReport(String title, List<PendingCommitmentWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingCommitmentWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingCommitmentWindowReport(title, totals, counts, clock.now());
    }
}
