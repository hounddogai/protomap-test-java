package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close tiers. Empty fields match all. */
public record PeriodCloseTierQuery(String unit, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseTier item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseTier> apply(List<PeriodCloseTier> items) {
        List<PeriodCloseTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
