package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling cash position forecasts. Empty fields match all. */
public record RollingCashPositionForecastQuery(String segment, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RollingCashPositionForecast item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingCashPositionForecast> apply(List<RollingCashPositionForecast> items) {
        List<RollingCashPositionForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
