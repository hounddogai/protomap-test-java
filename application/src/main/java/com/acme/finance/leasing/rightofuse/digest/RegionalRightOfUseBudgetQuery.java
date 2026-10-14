package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional right of use budgets. Empty fields match all. */
public record RegionalRightOfUseBudgetQuery(String name, double minCost, List<String> statuses, int limit) {
    public boolean matches(RegionalRightOfUseBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<RegionalRightOfUseBudget> apply(List<RegionalRightOfUseBudget> items) {
        List<RegionalRightOfUseBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
