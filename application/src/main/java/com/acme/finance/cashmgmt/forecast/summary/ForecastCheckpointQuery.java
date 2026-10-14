package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects forecast checkpoints. Empty fields match all. */
public record ForecastCheckpointQuery(String locale, double minCost, List<String> statuses, int limit) {
    public boolean matches(ForecastCheckpoint item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ForecastCheckpoint> apply(List<ForecastCheckpoint> items) {
        List<ForecastCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
