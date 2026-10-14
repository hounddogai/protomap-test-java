package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultStandalonePriceProposalReports {
    private DefaultStandalonePriceProposalReports() {}

    public static DefaultStandalonePriceProposalReport buildDefaultStandalonePriceProposalReport(String title, List<DefaultStandalonePriceProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultStandalonePriceProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultStandalonePriceProposalReport(title, totals, counts, clock.now());
    }
}
