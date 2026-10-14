package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan budgets. Empty fields match all. */
public record HeadcountPlanBudgetQuery(String name, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanBudget> apply(List<HeadcountPlanBudget> items) {
        List<HeadcountPlanBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
