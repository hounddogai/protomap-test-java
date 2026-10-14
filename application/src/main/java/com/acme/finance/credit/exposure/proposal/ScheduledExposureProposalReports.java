package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledExposureProposalReports {
    private ScheduledExposureProposalReports() {}

    public static ScheduledExposureProposalReport buildScheduledExposureProposalReport(String title, List<ScheduledExposureProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledExposureProposal item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledExposureProposalReport(title, totals, counts, clock.now());
    }
}
