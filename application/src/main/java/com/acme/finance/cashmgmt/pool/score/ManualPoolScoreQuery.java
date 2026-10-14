package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual pool scores. Empty fields match all. */
public record ManualPoolScoreQuery(String country, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ManualPoolScore item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<ManualPoolScore> apply(List<ManualPoolScore> items) {
        List<ManualPoolScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
