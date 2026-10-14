package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule exceptions. Empty fields match all. */
public record PaymentScheduleExceptionQuery(String unit, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleException item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleException> apply(List<PaymentScheduleException> items) {
        List<PaymentScheduleException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
