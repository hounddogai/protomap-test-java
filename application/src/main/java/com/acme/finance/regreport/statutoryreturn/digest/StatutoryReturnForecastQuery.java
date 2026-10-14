package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return forecasts. Empty fields match all. */
public record StatutoryReturnForecastQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnForecast> apply(List<StatutoryReturnForecast> items) {
        List<StatutoryReturnForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
