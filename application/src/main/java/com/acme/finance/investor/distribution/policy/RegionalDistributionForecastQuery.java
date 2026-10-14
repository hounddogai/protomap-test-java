package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional distribution forecasts. Empty fields match all. */
public record RegionalDistributionForecastQuery(String source, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalDistributionForecast item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalDistributionForecast> apply(List<RegionalDistributionForecast> items) {
        List<RegionalDistributionForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
