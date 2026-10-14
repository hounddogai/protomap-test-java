package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close budgets. Empty fields match all. */
public record PeriodCloseBudgetQuery(String segment, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseBudget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PeriodCloseBudget> apply(List<PeriodCloseBudget> items) {
        List<PeriodCloseBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
