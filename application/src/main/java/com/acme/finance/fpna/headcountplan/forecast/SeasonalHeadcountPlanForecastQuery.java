package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal headcount plan forecasts. Empty fields match all. */
public record SeasonalHeadcountPlanForecastQuery(String country, double minAmount, List<String> statuses, int limit) {
    public boolean matches(SeasonalHeadcountPlanForecast item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalHeadcountPlanForecast> apply(List<SeasonalHeadcountPlanForecast> items) {
        List<SeasonalHeadcountPlanForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
