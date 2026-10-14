package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled commitment snapshots. Empty fields match all. */
public record ScheduledCommitmentSnapshotQuery(String title, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(ScheduledCommitmentSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCommitmentSnapshot> apply(List<ScheduledCommitmentSnapshot> items) {
        List<ScheduledCommitmentSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
