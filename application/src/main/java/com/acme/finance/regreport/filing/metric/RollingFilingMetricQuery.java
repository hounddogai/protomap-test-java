package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling filing metrics. Empty fields match all. */
public record RollingFilingMetricQuery(String name, int minPriority, List<String> statuses, int limit) {
    public boolean matches(RollingFilingMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingFilingMetric> apply(List<RollingFilingMetric> items) {
        List<RollingFilingMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
