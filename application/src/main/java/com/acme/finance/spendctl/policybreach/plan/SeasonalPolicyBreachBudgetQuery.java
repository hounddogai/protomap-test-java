package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal policy breach budgets. Empty fields match all. */
public record SeasonalPolicyBreachBudgetQuery(
        String category,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalPolicyBreachBudget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalPolicyBreachBudget> apply(List<SeasonalPolicyBreachBudget> items) {
        List<SeasonalPolicyBreachBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
