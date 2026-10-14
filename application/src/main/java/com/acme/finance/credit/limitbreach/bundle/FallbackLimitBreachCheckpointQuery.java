package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback limit breach checkpoints. Empty fields match all. */
public record FallbackLimitBreachCheckpointQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(FallbackLimitBreachCheckpoint item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackLimitBreachCheckpoint> apply(List<FallbackLimitBreachCheckpoint> items) {
        List<FallbackLimitBreachCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
