package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled payment schedule proposals. Empty fields match all. */
public record ScheduledPaymentScheduleProposalQuery(String name, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(ScheduledPaymentScheduleProposal item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledPaymentScheduleProposal> apply(List<ScheduledPaymentScheduleProposal> items) {
        List<ScheduledPaymentScheduleProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
