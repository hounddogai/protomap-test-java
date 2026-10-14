package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched nexus cycles. Empty fields match all. */
public record BatchedNexusCycleQuery(String segment, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(BatchedNexusCycle item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedNexusCycle> apply(List<BatchedNexusCycle> items) {
        List<BatchedNexusCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
