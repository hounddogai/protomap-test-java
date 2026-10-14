package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule preferences. Empty fields match all. */
public record PaymentSchedulePreferenceQuery(String region, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PaymentSchedulePreference item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<PaymentSchedulePreference> apply(List<PaymentSchedulePreference> items) {
        List<PaymentSchedulePreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
