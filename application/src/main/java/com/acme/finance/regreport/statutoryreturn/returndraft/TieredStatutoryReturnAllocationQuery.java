package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered statutory return allocations. Empty fields match all. */
public record TieredStatutoryReturnAllocationQuery(
        String segment,
        double minExposure,
        List<String> statuses,
        int limit) {
    public boolean matches(TieredStatutoryReturnAllocation item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredStatutoryReturnAllocation> apply(List<TieredStatutoryReturnAllocation> items) {
        List<TieredStatutoryReturnAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
