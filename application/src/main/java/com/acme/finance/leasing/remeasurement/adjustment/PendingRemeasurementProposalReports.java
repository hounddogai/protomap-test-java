package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRemeasurementProposalReports {
    private PendingRemeasurementProposalReports() {}

    public static PendingRemeasurementProposalReport buildPendingRemeasurementProposalReport(String title, List<PendingRemeasurementProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingRemeasurementProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingRemeasurementProposalReport(title, totals, counts, clock.now());
    }
}
