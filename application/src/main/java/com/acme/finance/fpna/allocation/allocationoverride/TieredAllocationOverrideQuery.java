package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered allocation overrides. Empty fields match all. */
public record TieredAllocationOverrideQuery(String segment, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(TieredAllocationOverride item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredAllocationOverride> apply(List<TieredAllocationOverride> items) {
        List<TieredAllocationOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
