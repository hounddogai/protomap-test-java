package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects consolidation allocations. Empty fields match all. */
public record ConsolidationAllocationQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(ConsolidationAllocation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ConsolidationAllocation> apply(List<ConsolidationAllocation> items) {
        List<ConsolidationAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
