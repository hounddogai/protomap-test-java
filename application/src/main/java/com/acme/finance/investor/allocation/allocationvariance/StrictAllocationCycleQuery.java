package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict allocation cycles. Empty fields match all. */
public record StrictAllocationCycleQuery(String region, double minRate, List<String> statuses, int limit) {
    public boolean matches(StrictAllocationCycle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictAllocationCycle> apply(List<StrictAllocationCycle> items) {
        List<StrictAllocationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
