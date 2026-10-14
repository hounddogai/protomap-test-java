package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback consolidation allocations. Empty fields match all. */
public record FallbackConsolidationAllocationQuery(
        String title,
        double minThreshold,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackConsolidationAllocation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<FallbackConsolidationAllocation> apply(List<FallbackConsolidationAllocation> items) {
        List<FallbackConsolidationAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
