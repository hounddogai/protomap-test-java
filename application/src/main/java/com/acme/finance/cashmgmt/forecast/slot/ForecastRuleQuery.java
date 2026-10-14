package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects forecast rules. Empty fields match all. */
public record ForecastRuleQuery(String title, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(ForecastRule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ForecastRule> apply(List<ForecastRule> items) {
        List<ForecastRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
