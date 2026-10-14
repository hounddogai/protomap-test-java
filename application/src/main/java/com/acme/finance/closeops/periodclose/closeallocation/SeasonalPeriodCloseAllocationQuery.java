package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal period close allocations. Empty fields match all. */
public record SeasonalPeriodCloseAllocationQuery(String unit, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(SeasonalPeriodCloseAllocation item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalPeriodCloseAllocation> apply(List<SeasonalPeriodCloseAllocation> items) {
        List<SeasonalPeriodCloseAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
