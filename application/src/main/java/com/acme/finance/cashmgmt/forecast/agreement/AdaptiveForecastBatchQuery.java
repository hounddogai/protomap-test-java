package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive forecast batches. Empty fields match all. */
public record AdaptiveForecastBatchQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveForecastBatch item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveForecastBatch> apply(List<AdaptiveForecastBatch> items) {
        List<AdaptiveForecastBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
