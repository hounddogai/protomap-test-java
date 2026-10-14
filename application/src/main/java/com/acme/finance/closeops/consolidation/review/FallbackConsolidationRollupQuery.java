package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback consolidation rollups. Empty fields match all. */
public record FallbackConsolidationRollupQuery(String region, int minPriority, List<String> statuses, int limit) {
    public boolean matches(FallbackConsolidationRollup item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackConsolidationRollup> apply(List<FallbackConsolidationRollup> items) {
        List<FallbackConsolidationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
