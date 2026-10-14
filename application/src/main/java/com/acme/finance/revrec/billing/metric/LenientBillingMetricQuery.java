package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient billing metrics. Empty fields match all. */
public record LenientBillingMetricQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(LenientBillingMetric item) {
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

    public List<LenientBillingMetric> apply(List<LenientBillingMetric> items) {
        List<LenientBillingMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
