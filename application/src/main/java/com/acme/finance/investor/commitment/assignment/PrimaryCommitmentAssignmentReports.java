package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCommitmentAssignmentReports {
    private PrimaryCommitmentAssignmentReports() {}

    public static PrimaryCommitmentAssignmentReport buildPrimaryCommitmentAssignmentReport(String title, List<PrimaryCommitmentAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryCommitmentAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryCommitmentAssignmentReport(title, totals, counts, clock.now());
    }
}
