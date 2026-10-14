package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered sweep forecasts. Empty fields match all. */
public record TieredSweepForecastQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(TieredSweepForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredSweepForecast> apply(List<TieredSweepForecast> items) {
        List<TieredSweepForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
