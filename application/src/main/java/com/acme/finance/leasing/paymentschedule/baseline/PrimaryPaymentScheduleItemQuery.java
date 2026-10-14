package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary payment schedule items. Empty fields match all. */
public record PrimaryPaymentScheduleItemQuery(String category, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PrimaryPaymentScheduleItem item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryPaymentScheduleItem> apply(List<PrimaryPaymentScheduleItem> items) {
        List<PrimaryPaymentScheduleItem> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
