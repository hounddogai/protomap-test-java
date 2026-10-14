package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule requests. Empty fields match all. */
public record PaymentScheduleRequestQuery(String label, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleRequest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleRequest> apply(List<PaymentScheduleRequest> items) {
        List<PaymentScheduleRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
