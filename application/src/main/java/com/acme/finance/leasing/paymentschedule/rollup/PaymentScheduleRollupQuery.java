package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule rollups. Empty fields match all. */
public record PaymentScheduleRollupQuery(String segment, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleRollup item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleRollup> apply(List<PaymentScheduleRollup> items) {
        List<PaymentScheduleRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
