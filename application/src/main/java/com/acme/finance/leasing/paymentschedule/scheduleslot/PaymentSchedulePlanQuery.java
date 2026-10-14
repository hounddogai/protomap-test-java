package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule plans. Empty fields match all. */
public record PaymentSchedulePlanQuery(String name, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PaymentSchedulePlan item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentSchedulePlan> apply(List<PaymentSchedulePlan> items) {
        List<PaymentSchedulePlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
