package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted sweep forecasts. Empty fields match all. */
public record WeightedSweepForecastQuery(String label, double minWeight, List<String> statuses, int limit) {
    public boolean matches(WeightedSweepForecast item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedSweepForecast> apply(List<WeightedSweepForecast> items) {
        List<WeightedSweepForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
