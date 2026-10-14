package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling distribution variances. Empty fields match all. */
public record RollingDistributionVarianceQuery(String label, double minWeight, List<String> statuses, int limit) {
    public boolean matches(RollingDistributionVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingDistributionVariance> apply(List<RollingDistributionVariance> items) {
        List<RollingDistributionVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
