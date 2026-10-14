package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback provision forecasts. Empty fields match all. */
public record FallbackProvisionForecastQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(FallbackProvisionForecast item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<FallbackProvisionForecast> apply(List<FallbackProvisionForecast> items) {
        List<FallbackProvisionForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
