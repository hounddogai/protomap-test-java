package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped filing allocations. Empty fields match all. */
public record CappedFilingAllocationQuery(String category, int minPriority, List<String> statuses, int limit) {
    public boolean matches(CappedFilingAllocation item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedFilingAllocation> apply(List<CappedFilingAllocation> items) {
        List<CappedFilingAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
