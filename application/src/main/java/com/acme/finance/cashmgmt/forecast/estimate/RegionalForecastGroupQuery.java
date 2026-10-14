package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional forecast groups. Empty fields match all. */
public record RegionalForecastGroupQuery(String locale, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(RegionalForecastGroup item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<RegionalForecastGroup> apply(List<RegionalForecastGroup> items) {
        List<RegionalForecastGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
