package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered sweep cycles. Empty fields match all. */
public record TieredSweepCycleQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(TieredSweepCycle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredSweepCycle> apply(List<TieredSweepCycle> items) {
        List<TieredSweepCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
