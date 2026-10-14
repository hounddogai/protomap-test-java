package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback distribution variances. Empty fields match all. */
public record FallbackDistributionVarianceQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(FallbackDistributionVariance item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackDistributionVariance> apply(List<FallbackDistributionVariance> items) {
        List<FallbackDistributionVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
