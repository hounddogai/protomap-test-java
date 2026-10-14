package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted allocation entries. Empty fields match all. */
public record WeightedAllocationEntryQuery(String channel, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(WeightedAllocationEntry item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<WeightedAllocationEntry> apply(List<WeightedAllocationEntry> items) {
        List<WeightedAllocationEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
