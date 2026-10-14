package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered right of use budgets. Empty fields match all. */
public record TieredRightOfUseBudgetQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(TieredRightOfUseBudget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredRightOfUseBudget> apply(List<TieredRightOfUseBudget> items) {
        List<TieredRightOfUseBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
