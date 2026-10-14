package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects spend limit metrics. Empty fields match all. */
public record SpendLimitMetricQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(SpendLimitMetric item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<SpendLimitMetric> apply(List<SpendLimitMetric> items) {
        List<SpendLimitMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
