package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive exposure metrics. Empty fields match all. */
public record AdaptiveExposureMetricQuery(String label, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(AdaptiveExposureMetric item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveExposureMetric> apply(List<AdaptiveExposureMetric> items) {
        List<AdaptiveExposureMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
