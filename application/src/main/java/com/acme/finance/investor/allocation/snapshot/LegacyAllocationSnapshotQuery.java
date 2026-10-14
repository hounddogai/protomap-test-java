package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy allocation snapshots. Empty fields match all. */
public record LegacyAllocationSnapshotQuery(String channel, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(LegacyAllocationSnapshot item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAllocationSnapshot> apply(List<LegacyAllocationSnapshot> items) {
        List<LegacyAllocationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
