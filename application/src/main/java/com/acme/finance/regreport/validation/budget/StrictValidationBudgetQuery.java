package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict validation budgets. Empty fields match all. */
public record StrictValidationBudgetQuery(String name, int minLimit, List<String> statuses, int limit) {
    public boolean matches(StrictValidationBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictValidationBudget> apply(List<StrictValidationBudget> items) {
        List<StrictValidationBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
