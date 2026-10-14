package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary allocation adjustments. Empty fields match all. */
public record PrimaryAllocationAdjustmentQuery(String channel, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(PrimaryAllocationAdjustment item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryAllocationAdjustment> apply(List<PrimaryAllocationAdjustment> items) {
        List<PrimaryAllocationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
