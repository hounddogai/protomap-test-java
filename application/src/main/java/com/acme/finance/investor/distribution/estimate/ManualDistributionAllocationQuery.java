package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual distribution allocations. Empty fields match all. */
public record ManualDistributionAllocationQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ManualDistributionAllocation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualDistributionAllocation> apply(List<ManualDistributionAllocation> items) {
        List<ManualDistributionAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
