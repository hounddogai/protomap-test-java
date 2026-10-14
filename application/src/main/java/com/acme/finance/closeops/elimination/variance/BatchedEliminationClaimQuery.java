package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched elimination claims. Empty fields match all. */
public record BatchedEliminationClaimQuery(String channel, double minWeight, List<String> statuses, int limit) {
    public boolean matches(BatchedEliminationClaim item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedEliminationClaim> apply(List<BatchedEliminationClaim> items) {
        List<BatchedEliminationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
