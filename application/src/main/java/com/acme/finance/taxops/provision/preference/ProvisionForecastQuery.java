package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision forecasts. Empty fields match all. */
public record ProvisionForecastQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ProvisionForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionForecast> apply(List<ProvisionForecast> items) {
        List<ProvisionForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
