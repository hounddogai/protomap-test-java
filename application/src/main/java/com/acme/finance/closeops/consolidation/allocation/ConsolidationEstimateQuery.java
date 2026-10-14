package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects consolidation estimates. Empty fields match all. */
public record ConsolidationEstimateQuery(String name, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ConsolidationEstimate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<ConsolidationEstimate> apply(List<ConsolidationEstimate> items) {
        List<ConsolidationEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
