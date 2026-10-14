package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach checkpoints. Empty fields match all. */
public record LimitBreachCheckpointQuery(String unit, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(LimitBreachCheckpoint item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LimitBreachCheckpoint> apply(List<LimitBreachCheckpoint> items) {
        List<LimitBreachCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
