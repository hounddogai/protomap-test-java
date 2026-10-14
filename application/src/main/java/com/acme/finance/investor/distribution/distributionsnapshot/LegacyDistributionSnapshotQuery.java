package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy distribution snapshots. Empty fields match all. */
public record LegacyDistributionSnapshotQuery(String source, int minSequence, List<String> statuses, int limit) {
    public boolean matches(LegacyDistributionSnapshot item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyDistributionSnapshot> apply(List<LegacyDistributionSnapshot> items) {
        List<LegacyDistributionSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
