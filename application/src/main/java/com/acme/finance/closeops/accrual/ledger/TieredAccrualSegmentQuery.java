package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered accrual segments. Empty fields match all. */
public record TieredAccrualSegmentQuery(String category, double minWeight, List<String> statuses, int limit) {
    public boolean matches(TieredAccrualSegment item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredAccrualSegment> apply(List<TieredAccrualSegment> items) {
        List<TieredAccrualSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
