package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled billing checkpoints. Empty fields match all. */
public record ScheduledBillingCheckpointQuery(String segment, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledBillingCheckpoint item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<ScheduledBillingCheckpoint> apply(List<ScheduledBillingCheckpoint> items) {
        List<ScheduledBillingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
