package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy accrual snapshots. Empty fields match all. */
public record LegacyAccrualSnapshotQuery(String label, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(LegacyAccrualSnapshot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAccrualSnapshot> apply(List<LegacyAccrualSnapshot> items) {
        List<LegacyAccrualSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
