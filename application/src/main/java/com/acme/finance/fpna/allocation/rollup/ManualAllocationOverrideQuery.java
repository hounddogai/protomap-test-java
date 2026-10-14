package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual allocation overrides. Empty fields match all. */
public record ManualAllocationOverrideQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(ManualAllocationOverride item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualAllocationOverride> apply(List<ManualAllocationOverride> items) {
        List<ManualAllocationOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
