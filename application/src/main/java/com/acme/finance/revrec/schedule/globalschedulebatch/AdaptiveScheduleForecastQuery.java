package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive schedule forecasts. Empty fields match all. */
public record AdaptiveScheduleForecastQuery(String name, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(AdaptiveScheduleForecast item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveScheduleForecast> apply(List<AdaptiveScheduleForecast> items) {
        List<AdaptiveScheduleForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
