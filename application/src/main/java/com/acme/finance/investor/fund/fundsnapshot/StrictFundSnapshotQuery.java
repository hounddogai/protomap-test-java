package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict fund snapshots. Empty fields match all. */
public record StrictFundSnapshotQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(StrictFundSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictFundSnapshot> apply(List<StrictFundSnapshot> items) {
        List<StrictFundSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
