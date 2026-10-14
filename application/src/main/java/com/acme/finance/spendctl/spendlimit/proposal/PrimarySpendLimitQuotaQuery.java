package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary spend limit quotas. Empty fields match all. */
public record PrimarySpendLimitQuotaQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PrimarySpendLimitQuota item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PrimarySpendLimitQuota> apply(List<PrimarySpendLimitQuota> items) {
        List<PrimarySpendLimitQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
