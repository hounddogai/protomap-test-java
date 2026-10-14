package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule milestones. Empty fields match all. */
public record PaymentScheduleMilestoneQuery(String label, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleMilestone> apply(List<PaymentScheduleMilestone> items) {
        List<PaymentScheduleMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
