package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled allocation cycles. Empty fields match all. */
public record ScheduledAllocationCycleQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledAllocationCycle item) {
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

    public List<ScheduledAllocationCycle> apply(List<ScheduledAllocationCycle> items) {
        List<ScheduledAllocationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
