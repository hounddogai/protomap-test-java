package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered policy breach scores. Empty fields match all. */
public record TieredPolicyBreachScoreQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(TieredPolicyBreachScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<TieredPolicyBreachScore> apply(List<TieredPolicyBreachScore> items) {
        List<TieredPolicyBreachScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
