package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule scores. Empty fields match all. */
public record PaymentScheduleScoreQuery(String category, double minCost, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleScore item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleScore> apply(List<PaymentScheduleScore> items) {
        List<PaymentScheduleScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
