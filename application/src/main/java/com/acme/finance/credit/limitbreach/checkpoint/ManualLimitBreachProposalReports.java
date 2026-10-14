package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLimitBreachProposalReports {
    private ManualLimitBreachProposalReports() {}

    public static ManualLimitBreachProposalReport buildManualLimitBreachProposalReport(String title, List<ManualLimitBreachProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualLimitBreachProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualLimitBreachProposalReport(title, totals, counts, clock.now());
    }
}
