package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global tax return metrics. Empty fields match all. */
public record GlobalTaxReturnMetricQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(GlobalTaxReturnMetric item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalTaxReturnMetric> apply(List<GlobalTaxReturnMetric> items) {
        List<GlobalTaxReturnMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
