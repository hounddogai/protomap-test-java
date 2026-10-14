package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted forecast batches. Empty fields match all. */
public record WeightedForecastBatchQuery(String channel, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(WeightedForecastBatch item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<WeightedForecastBatch> apply(List<WeightedForecastBatch> items) {
        List<WeightedForecastBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
