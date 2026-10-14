package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default payment schedule budgets. Empty fields match all. */
public record DefaultPaymentScheduleBudgetQuery(String unit, double minExposure, List<String> statuses, int limit) {
    public boolean matches(DefaultPaymentScheduleBudget item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultPaymentScheduleBudget> apply(List<DefaultPaymentScheduleBudget> items) {
        List<DefaultPaymentScheduleBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
