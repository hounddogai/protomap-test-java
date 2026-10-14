package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual period close tiers. Empty fields match all. */
public record ManualPeriodCloseTierQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(ManualPeriodCloseTier item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<ManualPeriodCloseTier> apply(List<ManualPeriodCloseTier> items) {
        List<ManualPeriodCloseTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
