package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending rating metrics. Empty fields match all. */
public record PendingRatingMetricQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PendingRatingMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingRatingMetric> apply(List<PendingRatingMetric> items) {
        List<PendingRatingMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
