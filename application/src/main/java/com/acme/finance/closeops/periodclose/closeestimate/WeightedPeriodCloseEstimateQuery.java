package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted period close estimates. Empty fields match all. */
public record WeightedPeriodCloseEstimateQuery(String title, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(WeightedPeriodCloseEstimate item) {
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

    public List<WeightedPeriodCloseEstimate> apply(List<WeightedPeriodCloseEstimate> items) {
        List<WeightedPeriodCloseEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
