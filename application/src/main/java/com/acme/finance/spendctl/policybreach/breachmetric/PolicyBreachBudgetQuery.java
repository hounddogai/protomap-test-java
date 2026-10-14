package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach budgets. Empty fields match all. */
public record PolicyBreachBudgetQuery(String name, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachBudget> apply(List<PolicyBreachBudget> items) {
        List<PolicyBreachBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
