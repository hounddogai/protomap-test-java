package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped remeasurement summaries. Empty fields match all. */
public record CappedRemeasurementSummaryQuery(String locale, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(CappedRemeasurementSummary item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<CappedRemeasurementSummary> apply(List<CappedRemeasurementSummary> items) {
        List<CappedRemeasurementSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
