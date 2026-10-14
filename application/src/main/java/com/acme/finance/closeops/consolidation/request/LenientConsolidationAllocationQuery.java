package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient consolidation allocations. Empty fields match all. */
public record LenientConsolidationAllocationQuery(String name, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(LenientConsolidationAllocation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientConsolidationAllocation> apply(List<LenientConsolidationAllocation> items) {
        List<LenientConsolidationAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
