package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule targets. Empty fields match all. */
public record PaymentScheduleTargetQuery(String segment, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleTarget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleTarget> apply(List<PaymentScheduleTarget> items) {
        List<PaymentScheduleTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
