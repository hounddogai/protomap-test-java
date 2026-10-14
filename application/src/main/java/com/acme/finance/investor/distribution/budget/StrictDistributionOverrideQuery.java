package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict distribution overrides. Empty fields match all. */
public record StrictDistributionOverrideQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(StrictDistributionOverride item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StrictDistributionOverride> apply(List<StrictDistributionOverride> items) {
        List<StrictDistributionOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
