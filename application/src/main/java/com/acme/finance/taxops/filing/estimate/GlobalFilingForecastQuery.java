package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global filing forecasts. Empty fields match all. */
public record GlobalFilingForecastQuery(String title, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(GlobalFilingForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalFilingForecast> apply(List<GlobalFilingForecast> items) {
        List<GlobalFilingForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
