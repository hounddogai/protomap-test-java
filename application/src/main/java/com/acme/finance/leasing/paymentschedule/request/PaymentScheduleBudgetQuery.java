package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule budgets. Empty fields match all. */
public record PaymentScheduleBudgetQuery(String segment, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleBudget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleBudget> apply(List<PaymentScheduleBudget> items) {
        List<PaymentScheduleBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
