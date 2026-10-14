package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy contract forecasts. Empty fields match all. */
public record LegacyContractForecastQuery(String title, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(LegacyContractForecast item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyContractForecast> apply(List<LegacyContractForecast> items) {
        List<LegacyContractForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
