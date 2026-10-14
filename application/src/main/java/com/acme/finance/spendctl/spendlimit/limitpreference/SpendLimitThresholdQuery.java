package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects spend limit thresholds. Empty fields match all. */
public record SpendLimitThresholdQuery(String label, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(SpendLimitThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SpendLimitThreshold> apply(List<SpendLimitThreshold> items) {
        List<SpendLimitThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
