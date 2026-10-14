package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal accrual assignments. Empty fields match all. */
public record SeasonalAccrualAssignmentQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(SeasonalAccrualAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalAccrualAssignment> apply(List<SeasonalAccrualAssignment> items) {
        List<SeasonalAccrualAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
