package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects spend limit snapshots. Empty fields match all. */
public record SpendLimitSnapshotQuery(String segment, double minExposure, List<String> statuses, int limit) {
    public boolean matches(SpendLimitSnapshot item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SpendLimitSnapshot> apply(List<SpendLimitSnapshot> items) {
        List<SpendLimitSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
