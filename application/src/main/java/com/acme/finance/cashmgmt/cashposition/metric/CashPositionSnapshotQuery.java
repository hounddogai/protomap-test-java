package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position snapshots. Empty fields match all. */
public record CashPositionSnapshotQuery(String region, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(CashPositionSnapshot item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<CashPositionSnapshot> apply(List<CashPositionSnapshot> items) {
        List<CashPositionSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
