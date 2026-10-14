package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule proposals. Empty fields match all. */
public record PaymentScheduleProposalQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleProposal item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleProposal> apply(List<PaymentScheduleProposal> items) {
        List<PaymentScheduleProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
