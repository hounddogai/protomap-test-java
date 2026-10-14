package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule reviews. Empty fields match all. */
public record PaymentScheduleReviewQuery(String channel, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleReview item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleReview> apply(List<PaymentScheduleReview> items) {
        List<PaymentScheduleReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
