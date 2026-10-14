package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted forecast checkpoints. Empty fields match all. */
public record WeightedForecastCheckpointQuery(String country, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(WeightedForecastCheckpoint item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedForecastCheckpoint> apply(List<WeightedForecastCheckpoint> items) {
        List<WeightedForecastCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
