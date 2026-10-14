package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted forecast segments. Empty fields match all. */
public record WeightedForecastSegmentQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(WeightedForecastSegment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedForecastSegment> apply(List<WeightedForecastSegment> items) {
        List<WeightedForecastSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
