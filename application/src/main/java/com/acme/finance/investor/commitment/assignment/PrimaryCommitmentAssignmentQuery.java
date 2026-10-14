package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary commitment assignments. Empty fields match all. */
public record PrimaryCommitmentAssignmentQuery(String unit, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(PrimaryCommitmentAssignment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryCommitmentAssignment> apply(List<PrimaryCommitmentAssignment> items) {
        List<PrimaryCommitmentAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
