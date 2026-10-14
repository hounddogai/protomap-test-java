package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending provision metrics. Empty fields match all. */
public record PendingProvisionMetricQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PendingProvisionMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingProvisionMetric> apply(List<PendingProvisionMetric> items) {
        List<PendingProvisionMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
