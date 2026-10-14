package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered driver baselines. Empty fields match all. */
public record TieredDriverBaselineQuery(String label, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(TieredDriverBaseline item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredDriverBaseline> apply(List<TieredDriverBaseline> items) {
        List<TieredDriverBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
