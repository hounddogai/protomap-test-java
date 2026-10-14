package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted covenant tiers. Empty fields match all. */
public record WeightedCovenantTierQuery(String label, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(WeightedCovenantTier item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCovenantTier> apply(List<WeightedCovenantTier> items) {
        List<WeightedCovenantTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
