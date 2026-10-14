package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineProposalReports {
    private CreditLineProposalReports() {}

    public static CreditLineProposalReport buildCreditLineProposalReport(String title, List<CreditLineProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineProposalReport(title, totals, counts, clock.now());
    }
}
