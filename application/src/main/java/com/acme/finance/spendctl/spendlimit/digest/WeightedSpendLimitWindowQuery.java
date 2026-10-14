package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted spend limit windows. Empty fields match all. */
public record WeightedSpendLimitWindowQuery(String label, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(WeightedSpendLimitWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedSpendLimitWindow> apply(List<WeightedSpendLimitWindow> items) {
        List<WeightedSpendLimitWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
