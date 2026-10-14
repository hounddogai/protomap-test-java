package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy distribution estimates. Empty fields match all. */
public record LegacyDistributionEstimateQuery(String source, double minWeight, List<String> statuses, int limit) {
    public boolean matches(LegacyDistributionEstimate item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<LegacyDistributionEstimate> apply(List<LegacyDistributionEstimate> items) {
        List<LegacyDistributionEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
