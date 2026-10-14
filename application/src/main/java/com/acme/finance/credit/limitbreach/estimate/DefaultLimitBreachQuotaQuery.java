package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default limit breach quotas. Empty fields match all. */
public record DefaultLimitBreachQuotaQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(DefaultLimitBreachQuota item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultLimitBreachQuota> apply(List<DefaultLimitBreachQuota> items) {
        List<DefaultLimitBreachQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
