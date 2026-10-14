package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual commitment groups. Empty fields match all. */
public record ManualCommitmentGroupQuery(String title, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(ManualCommitmentGroup item) {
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

    public List<ManualCommitmentGroup> apply(List<ManualCommitmentGroup> items) {
        List<ManualCommitmentGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
