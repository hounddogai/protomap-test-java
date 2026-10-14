package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive distribution checkpoints. Empty fields match all. */
public record AdaptiveDistributionCheckpointQuery(
        String category,
        double minTaxRate,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptiveDistributionCheckpoint item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<AdaptiveDistributionCheckpoint> apply(List<AdaptiveDistributionCheckpoint> items) {
        List<AdaptiveDistributionCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
