package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan metrics. Empty fields match all. */
public record HeadcountPlanMetricQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanMetric item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanMetric> apply(List<HeadcountPlanMetric> items) {
        List<HeadcountPlanMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
