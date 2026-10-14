package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending headcount plan metrics. Empty fields match all. */
public record PendingHeadcountPlanMetricQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PendingHeadcountPlanMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PendingHeadcountPlanMetric> apply(List<PendingHeadcountPlanMetric> items) {
        List<PendingHeadcountPlanMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
