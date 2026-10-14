package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling policy breach metrics. Empty fields match all. */
public record RollingPolicyBreachMetricQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(RollingPolicyBreachMetric item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingPolicyBreachMetric> apply(List<RollingPolicyBreachMetric> items) {
        List<RollingPolicyBreachMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
