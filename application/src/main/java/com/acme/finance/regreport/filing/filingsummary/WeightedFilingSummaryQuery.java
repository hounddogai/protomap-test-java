package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted filing summaries. Empty fields match all. */
public record WeightedFilingSummaryQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WeightedFilingSummary item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedFilingSummary> apply(List<WeightedFilingSummary> items) {
        List<WeightedFilingSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
