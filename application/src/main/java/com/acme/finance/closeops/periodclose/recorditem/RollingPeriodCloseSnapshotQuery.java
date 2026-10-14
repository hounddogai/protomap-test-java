package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling period close snapshots. Empty fields match all. */
public record RollingPeriodCloseSnapshotQuery(String segment, int minVersion, List<String> statuses, int limit) {
    public boolean matches(RollingPeriodCloseSnapshot item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingPeriodCloseSnapshot> apply(List<RollingPeriodCloseSnapshot> items) {
        List<RollingPeriodCloseSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
