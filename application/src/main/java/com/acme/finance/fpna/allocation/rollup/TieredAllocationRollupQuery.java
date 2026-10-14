package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered allocation rollups. Empty fields match all. */
public record TieredAllocationRollupQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(TieredAllocationRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredAllocationRollup> apply(List<TieredAllocationRollup> items) {
        List<TieredAllocationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
