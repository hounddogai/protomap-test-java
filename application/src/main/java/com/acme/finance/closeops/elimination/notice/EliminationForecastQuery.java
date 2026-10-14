package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects elimination forecasts. Empty fields match all. */
public record EliminationForecastQuery(String source, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(EliminationForecast item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<EliminationForecast> apply(List<EliminationForecast> items) {
        List<EliminationForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
