package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback elimination batches. Empty fields match all. */
public record FallbackEliminationBatchQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(FallbackEliminationBatch item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<FallbackEliminationBatch> apply(List<FallbackEliminationBatch> items) {
        List<FallbackEliminationBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
