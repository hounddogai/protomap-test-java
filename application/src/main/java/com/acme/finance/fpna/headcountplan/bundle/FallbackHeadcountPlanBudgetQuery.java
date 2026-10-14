package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback headcount plan budgets. Empty fields match all. */
public record FallbackHeadcountPlanBudgetQuery(String category, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(FallbackHeadcountPlanBudget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackHeadcountPlanBudget> apply(List<FallbackHeadcountPlanBudget> items) {
        List<FallbackHeadcountPlanBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
