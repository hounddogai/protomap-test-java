package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling fund snapshots. Empty fields match all. */
public record RollingFundSnapshotQuery(String category, double minMargin, List<String> statuses, int limit) {
    public boolean matches(RollingFundSnapshot item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingFundSnapshot> apply(List<RollingFundSnapshot> items) {
        List<RollingFundSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
