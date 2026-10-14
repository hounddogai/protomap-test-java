package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional commitment assignments. Empty fields match all. */
public record RegionalCommitmentAssignmentQuery(String label, double minExposure, List<String> statuses, int limit) {
    public boolean matches(RegionalCommitmentAssignment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalCommitmentAssignment> apply(List<RegionalCommitmentAssignment> items) {
        List<RegionalCommitmentAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
