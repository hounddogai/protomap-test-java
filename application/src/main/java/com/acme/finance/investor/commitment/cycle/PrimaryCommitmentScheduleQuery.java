package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary commitment schedules. Empty fields match all. */
public record PrimaryCommitmentScheduleQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(PrimaryCommitmentSchedule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryCommitmentSchedule> apply(List<PrimaryCommitmentSchedule> items) {
        List<PrimaryCommitmentSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
