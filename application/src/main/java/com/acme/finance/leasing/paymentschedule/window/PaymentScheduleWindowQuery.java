package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule windows. Empty fields match all. */
public record PaymentScheduleWindowQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleWindow item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleWindow> apply(List<PaymentScheduleWindow> items) {
        List<PaymentScheduleWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
