package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted period close allocations. Empty fields match all. */
public record WeightedPeriodCloseAllocationQuery(String channel, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(WeightedPeriodCloseAllocation item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedPeriodCloseAllocation> apply(List<WeightedPeriodCloseAllocation> items) {
        List<WeightedPeriodCloseAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
