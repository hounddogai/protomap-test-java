package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional accrual claims. Empty fields match all. */
public record RegionalAccrualClaimQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(RegionalAccrualClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalAccrualClaim> apply(List<RegionalAccrualClaim> items) {
        List<RegionalAccrualClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
