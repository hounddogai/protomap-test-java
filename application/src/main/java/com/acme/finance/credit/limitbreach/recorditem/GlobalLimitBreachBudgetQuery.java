package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global limit breach budgets. Empty fields match all. */
public record GlobalLimitBreachBudgetQuery(String category, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(GlobalLimitBreachBudget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalLimitBreachBudget> apply(List<GlobalLimitBreachBudget> items) {
        List<GlobalLimitBreachBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
