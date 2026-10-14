package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects allocation checkpoints. Empty fields match all. */
public record AllocationCheckpointQuery(String unit, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(AllocationCheckpoint item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<AllocationCheckpoint> apply(List<AllocationCheckpoint> items) {
        List<AllocationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
