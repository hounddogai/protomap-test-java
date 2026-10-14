package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback elimination cycles. Empty fields match all. */
public record FallbackEliminationCycleQuery(String category, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(FallbackEliminationCycle item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackEliminationCycle> apply(List<FallbackEliminationCycle> items) {
        List<FallbackEliminationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
