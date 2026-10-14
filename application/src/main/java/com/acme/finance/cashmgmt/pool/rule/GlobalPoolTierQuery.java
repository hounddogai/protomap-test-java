package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global pool tiers. Empty fields match all. */
public record GlobalPoolTierQuery(String label, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(GlobalPoolTier item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalPoolTier> apply(List<GlobalPoolTier> items) {
        List<GlobalPoolTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
