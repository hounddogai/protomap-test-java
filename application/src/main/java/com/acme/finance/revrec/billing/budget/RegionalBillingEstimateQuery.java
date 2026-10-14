package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional billing estimates. Empty fields match all. */
public record RegionalBillingEstimateQuery(String region, double minRatio, List<String> statuses, int limit) {
    public boolean matches(RegionalBillingEstimate item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalBillingEstimate> apply(List<RegionalBillingEstimate> items) {
        List<RegionalBillingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
