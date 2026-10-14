package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending commitment snapshots. Empty fields match all. */
public record PendingCommitmentSnapshotQuery(String region, int minPriority, List<String> statuses, int limit) {
    public boolean matches(PendingCommitmentSnapshot item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingCommitmentSnapshot> apply(List<PendingCommitmentSnapshot> items) {
        List<PendingCommitmentSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
