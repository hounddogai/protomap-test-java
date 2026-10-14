package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive payment schedule scores. Empty fields match all. */
public record AdaptivePaymentScheduleScoreQuery(
        String title,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptivePaymentScheduleScore item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<AdaptivePaymentScheduleScore> apply(List<AdaptivePaymentScheduleScore> items) {
        List<AdaptivePaymentScheduleScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
