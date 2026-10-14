package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered distribution budgets. Empty fields match all. */
public record TieredDistributionBudgetQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(TieredDistributionBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredDistributionBudget> apply(List<TieredDistributionBudget> items) {
        List<TieredDistributionBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
