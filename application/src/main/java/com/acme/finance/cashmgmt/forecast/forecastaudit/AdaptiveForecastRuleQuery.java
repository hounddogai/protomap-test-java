package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive forecast rules. Empty fields match all. */
public record AdaptiveForecastRuleQuery(String country, double minRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveForecastRule item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<AdaptiveForecastRule> apply(List<AdaptiveForecastRule> items) {
        List<AdaptiveForecastRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
