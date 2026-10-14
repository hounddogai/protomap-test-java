package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched allocation groups. Empty fields match all. */
public record BatchedAllocationGroupQuery(String label, double minRatio, List<String> statuses, int limit) {
    public boolean matches(BatchedAllocationGroup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedAllocationGroup> apply(List<BatchedAllocationGroup> items) {
        List<BatchedAllocationGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
