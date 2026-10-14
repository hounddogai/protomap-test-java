package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default forecast tiers. Empty fields match all. */
public record DefaultForecastTierQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(DefaultForecastTier item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultForecastTier> apply(List<DefaultForecastTier> items) {
        List<DefaultForecastTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
