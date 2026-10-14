package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal tax lot forecasts. Empty fields match all. */
public record SeasonalTaxLotForecastQuery(String title, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(SeasonalTaxLotForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<SeasonalTaxLotForecast> apply(List<SeasonalTaxLotForecast> items) {
        List<SeasonalTaxLotForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
