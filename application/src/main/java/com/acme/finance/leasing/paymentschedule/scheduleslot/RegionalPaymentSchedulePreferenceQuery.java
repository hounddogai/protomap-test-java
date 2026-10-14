package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional payment schedule preferences. Empty fields match all. */
public record RegionalPaymentSchedulePreferenceQuery(String locale, double minScore, List<String> statuses, int limit) {
    public boolean matches(RegionalPaymentSchedulePreference item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalPaymentSchedulePreference> apply(List<RegionalPaymentSchedulePreference> items) {
        List<RegionalPaymentSchedulePreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
