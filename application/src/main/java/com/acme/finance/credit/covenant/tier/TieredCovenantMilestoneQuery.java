package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered covenant milestones. Empty fields match all. */
public record TieredCovenantMilestoneQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(TieredCovenantMilestone item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredCovenantMilestone> apply(List<TieredCovenantMilestone> items) {
        List<TieredCovenantMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
