package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects deferral budgets. Empty fields match all. */
public record DeferralBudgetQuery(String unit, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(DeferralBudget item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DeferralBudget> apply(List<DeferralBudget> items) {
        List<DeferralBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
