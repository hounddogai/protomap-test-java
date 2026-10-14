package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched elimination policies. Empty fields match all. */
public record BatchedEliminationPolicyQuery(String country, double minScore, List<String> statuses, int limit) {
    public boolean matches(BatchedEliminationPolicy item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedEliminationPolicy> apply(List<BatchedEliminationPolicy> items) {
        List<BatchedEliminationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
