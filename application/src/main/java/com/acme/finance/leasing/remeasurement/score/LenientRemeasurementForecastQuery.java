package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient remeasurement forecasts. Empty fields match all. */
public record LenientRemeasurementForecastQuery(String source, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(LenientRemeasurementForecast item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientRemeasurementForecast> apply(List<LenientRemeasurementForecast> items) {
        List<LenientRemeasurementForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
