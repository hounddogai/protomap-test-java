package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending payment schedule targets. Empty fields match all. */
public record PendingPaymentScheduleTargetQuery(String country, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(PendingPaymentScheduleTarget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPaymentScheduleTarget> apply(List<PendingPaymentScheduleTarget> items) {
        List<PendingPaymentScheduleTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
