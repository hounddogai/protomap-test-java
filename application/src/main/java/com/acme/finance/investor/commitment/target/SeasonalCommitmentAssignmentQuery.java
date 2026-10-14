package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal commitment assignments. Empty fields match all. */
public record SeasonalCommitmentAssignmentQuery(String title, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(SeasonalCommitmentAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalCommitmentAssignment> apply(List<SeasonalCommitmentAssignment> items) {
        List<SeasonalCommitmentAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
