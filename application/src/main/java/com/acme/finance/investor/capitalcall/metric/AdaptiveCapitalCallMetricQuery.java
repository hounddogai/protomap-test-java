package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive capital call metrics. Empty fields match all. */
public record AdaptiveCapitalCallMetricQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCapitalCallMetric item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<AdaptiveCapitalCallMetric> apply(List<AdaptiveCapitalCallMetric> items) {
        List<AdaptiveCapitalCallMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
