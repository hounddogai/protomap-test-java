package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched pool slots. Empty fields match all. */
public record BatchedPoolSlotQuery(String label, double minBudget, List<String> statuses, int limit) {
    public boolean matches(BatchedPoolSlot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<BatchedPoolSlot> apply(List<BatchedPoolSlot> items) {
        List<BatchedPoolSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
