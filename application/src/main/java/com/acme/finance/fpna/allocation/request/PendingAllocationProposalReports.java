package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAllocationProposalReports {
    private PendingAllocationProposalReports() {}

    public static PendingAllocationProposalReport buildPendingAllocationProposalReport(String title, List<PendingAllocationProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingAllocationProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingAllocationProposalReport(title, totals, counts, clock.now());
    }
}
