package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default accrual snapshots. Empty fields match all. */
public record DefaultAccrualSnapshotQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(DefaultAccrualSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultAccrualSnapshot> apply(List<DefaultAccrualSnapshot> items) {
        List<DefaultAccrualSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
