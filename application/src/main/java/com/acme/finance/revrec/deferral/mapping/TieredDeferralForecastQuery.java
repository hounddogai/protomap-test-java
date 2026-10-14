package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered deferral forecasts. Empty fields match all. */
public record TieredDeferralForecastQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(TieredDeferralForecast item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredDeferralForecast> apply(List<TieredDeferralForecast> items) {
        List<TieredDeferralForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
