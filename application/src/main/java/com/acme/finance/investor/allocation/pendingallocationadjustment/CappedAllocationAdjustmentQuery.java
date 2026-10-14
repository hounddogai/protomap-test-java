package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped allocation adjustments. Empty fields match all. */
public record CappedAllocationAdjustmentQuery(String label, int minSequence, List<String> statuses, int limit) {
    public boolean matches(CappedAllocationAdjustment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<CappedAllocationAdjustment> apply(List<CappedAllocationAdjustment> items) {
        List<CappedAllocationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
