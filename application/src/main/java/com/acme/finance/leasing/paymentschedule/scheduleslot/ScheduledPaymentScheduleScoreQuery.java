package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled payment schedule scores. Empty fields match all. */
public record ScheduledPaymentScheduleScoreQuery(
        String locale,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledPaymentScheduleScore item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledPaymentScheduleScore> apply(List<ScheduledPaymentScheduleScore> items) {
        List<ScheduledPaymentScheduleScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
