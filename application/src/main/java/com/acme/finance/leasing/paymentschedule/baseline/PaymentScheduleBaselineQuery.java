package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule baselines. Empty fields match all. */
public record PaymentScheduleBaselineQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleBaseline item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleBaseline> apply(List<PaymentScheduleBaseline> items) {
        List<PaymentScheduleBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
