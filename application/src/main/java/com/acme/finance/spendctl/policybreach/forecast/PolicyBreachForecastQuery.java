package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach forecasts. Empty fields match all. */
public record PolicyBreachForecastQuery(String unit, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachForecast item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachForecast> apply(List<PolicyBreachForecast> items) {
        List<PolicyBreachForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
