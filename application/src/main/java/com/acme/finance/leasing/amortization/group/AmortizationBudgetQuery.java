package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects amortization budgets. Empty fields match all. */
public record AmortizationBudgetQuery(String country, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(AmortizationBudget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AmortizationBudget> apply(List<AmortizationBudget> items) {
        List<AmortizationBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
