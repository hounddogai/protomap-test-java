package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPaymentScheduleProposalReports {
    private ScheduledPaymentScheduleProposalReports() {}

    public static ScheduledPaymentScheduleProposalReport buildScheduledPaymentScheduleProposalReport(String title, List<ScheduledPaymentScheduleProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledPaymentScheduleProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledPaymentScheduleProposalReport(title, totals, counts, clock.now());
    }
}
