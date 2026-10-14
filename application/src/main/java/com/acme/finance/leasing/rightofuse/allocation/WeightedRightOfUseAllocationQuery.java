package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted right of use allocations. Empty fields match all. */
public record WeightedRightOfUseAllocationQuery(String source, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(WeightedRightOfUseAllocation item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedRightOfUseAllocation> apply(List<WeightedRightOfUseAllocation> items) {
        List<WeightedRightOfUseAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
