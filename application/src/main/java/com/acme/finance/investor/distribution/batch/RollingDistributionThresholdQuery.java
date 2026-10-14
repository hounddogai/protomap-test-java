package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling distribution thresholds. Empty fields match all. */
public record RollingDistributionThresholdQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(RollingDistributionThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingDistributionThreshold> apply(List<RollingDistributionThreshold> items) {
        List<RollingDistributionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
