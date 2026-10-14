package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects distribution profiles. Empty fields match all. */
public record DistributionProfileQuery(String label, double minCost, List<String> statuses, int limit) {
    public boolean matches(DistributionProfile item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DistributionProfile> apply(List<DistributionProfile> items) {
        List<DistributionProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
