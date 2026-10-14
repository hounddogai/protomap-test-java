package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule entries. Empty fields match all. */
public record PaymentScheduleEntryQuery(String channel, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleEntry item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<PaymentScheduleEntry> apply(List<PaymentScheduleEntry> items) {
        List<PaymentScheduleEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
