package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback vendor spend forecasts. Empty fields match all. */
public record FallbackVendorSpendForecastQuery(String name, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(FallbackVendorSpendForecast item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackVendorSpendForecast> apply(List<FallbackVendorSpendForecast> items) {
        List<FallbackVendorSpendForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
