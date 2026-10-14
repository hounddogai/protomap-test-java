package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched forecast exceptions. Empty fields match all. */
public record BatchedForecastExceptionQuery(String region, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(BatchedForecastException item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedForecastException> apply(List<BatchedForecastException> items) {
        List<BatchedForecastException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
