package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped allocation snapshots. Empty fields match all. */
public record CappedAllocationSnapshotQuery(String title, int minLimit, List<String> statuses, int limit) {
    public boolean matches(CappedAllocationSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAllocationSnapshot> apply(List<CappedAllocationSnapshot> items) {
        List<CappedAllocationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
