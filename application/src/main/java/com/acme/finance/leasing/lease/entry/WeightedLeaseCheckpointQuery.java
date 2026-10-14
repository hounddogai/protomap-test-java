package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted lease checkpoints. Empty fields match all. */
public record WeightedLeaseCheckpointQuery(String region, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(WeightedLeaseCheckpoint item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedLeaseCheckpoint> apply(List<WeightedLeaseCheckpoint> items) {
        List<WeightedLeaseCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
