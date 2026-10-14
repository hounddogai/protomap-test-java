package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict sweep cycles. Empty fields match all. */
public record StrictSweepCycleQuery(String category, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(StrictSweepCycle item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictSweepCycle> apply(List<StrictSweepCycle> items) {
        List<StrictSweepCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
