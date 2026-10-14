package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close allocations. Empty fields match all. */
public record PeriodCloseAllocationQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseAllocation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseAllocation> apply(List<PeriodCloseAllocation> items) {
        List<PeriodCloseAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
