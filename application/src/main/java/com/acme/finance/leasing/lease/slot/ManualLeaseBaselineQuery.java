package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual lease baselines. Empty fields match all. */
public record ManualLeaseBaselineQuery(String channel, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(ManualLeaseBaseline item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<ManualLeaseBaseline> apply(List<ManualLeaseBaseline> items) {
        List<ManualLeaseBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
