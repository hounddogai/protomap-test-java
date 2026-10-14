package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepProposalReports {
    private SweepProposalReports() {}

    public static SweepProposalReport buildSweepProposalReport(String title, List<SweepProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SweepProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SweepProposalReport(title, totals, counts, clock.now());
    }
}
