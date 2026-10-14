package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy covenant forecasts. Empty fields match all. */
public record LegacyCovenantForecastQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(LegacyCovenantForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCovenantForecast> apply(List<LegacyCovenantForecast> items) {
        List<LegacyCovenantForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
