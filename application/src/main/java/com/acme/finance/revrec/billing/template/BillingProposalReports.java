package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingProposalReports {
    private BillingProposalReports() {}

    public static BillingProposalReport buildBillingProposalReport(String title, List<BillingProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BillingProposal item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BillingProposalReport(title, totals, counts, clock.now());
    }
}
