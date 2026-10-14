package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling sweep forecasts. Empty fields match all. */
public record RollingSweepForecastQuery(String locale, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(RollingSweepForecast item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingSweepForecast> apply(List<RollingSweepForecast> items) {
        List<RollingSweepForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
