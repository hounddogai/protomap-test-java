package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending allocation forecasts. Empty fields match all. */
public record PendingAllocationForecastQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(PendingAllocationForecast item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingAllocationForecast> apply(List<PendingAllocationForecast> items) {
        List<PendingAllocationForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
