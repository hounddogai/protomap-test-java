package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled cash position checkpoints. Empty fields match all. */
public record ScheduledCashPositionCheckpointQuery(String source, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ScheduledCashPositionCheckpoint item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCashPositionCheckpoint> apply(List<ScheduledCashPositionCheckpoint> items) {
        List<ScheduledCashPositionCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
