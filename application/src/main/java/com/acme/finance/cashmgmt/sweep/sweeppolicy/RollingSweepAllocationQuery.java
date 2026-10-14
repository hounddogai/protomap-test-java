package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling sweep allocations. Empty fields match all. */
public record RollingSweepAllocationQuery(String region, double minRatio, List<String> statuses, int limit) {
    public boolean matches(RollingSweepAllocation item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingSweepAllocation> apply(List<RollingSweepAllocation> items) {
        List<RollingSweepAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
