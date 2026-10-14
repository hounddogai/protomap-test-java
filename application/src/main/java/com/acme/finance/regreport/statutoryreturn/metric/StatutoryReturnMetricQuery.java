package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return metrics. Empty fields match all. */
public record StatutoryReturnMetricQuery(String segment, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnMetric item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnMetric> apply(List<StatutoryReturnMetric> items) {
        List<StatutoryReturnMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
