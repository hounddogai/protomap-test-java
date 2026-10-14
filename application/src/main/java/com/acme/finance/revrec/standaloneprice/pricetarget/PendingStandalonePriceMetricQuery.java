package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending standalone price metrics. Empty fields match all. */
public record PendingStandalonePriceMetricQuery(String unit, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PendingStandalonePriceMetric item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingStandalonePriceMetric> apply(List<PendingStandalonePriceMetric> items) {
        List<PendingStandalonePriceMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
