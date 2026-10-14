package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects liquidity checkpoints. Empty fields match all. */
public record LiquidityCheckpointQuery(String label, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(LiquidityCheckpoint item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LiquidityCheckpoint> apply(List<LiquidityCheckpoint> items) {
        List<LiquidityCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
