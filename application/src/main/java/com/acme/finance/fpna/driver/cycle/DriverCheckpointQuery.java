package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects driver checkpoints. Empty fields match all. */
public record DriverCheckpointQuery(String channel, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(DriverCheckpoint item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DriverCheckpoint> apply(List<DriverCheckpoint> items) {
        List<DriverCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
