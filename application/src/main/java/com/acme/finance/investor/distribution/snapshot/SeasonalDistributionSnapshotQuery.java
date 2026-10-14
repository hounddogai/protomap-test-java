package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal distribution snapshots. Empty fields match all. */
public record SeasonalDistributionSnapshotQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(SeasonalDistributionSnapshot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalDistributionSnapshot> apply(List<SeasonalDistributionSnapshot> items) {
        List<SeasonalDistributionSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
