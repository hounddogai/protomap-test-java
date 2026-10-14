package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending plan version budgets. Empty fields match all. */
public record PendingPlanVersionBudgetQuery(String category, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(PendingPlanVersionBudget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPlanVersionBudget> apply(List<PendingPlanVersionBudget> items) {
        List<PendingPlanVersionBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
