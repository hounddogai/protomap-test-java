package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched tax lot metrics. Empty fields match all. */
public record BatchedTaxLotMetricQuery(String country, double minExposure, List<String> statuses, int limit) {
    public boolean matches(BatchedTaxLotMetric item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedTaxLotMetric> apply(List<BatchedTaxLotMetric> items) {
        List<BatchedTaxLotMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
