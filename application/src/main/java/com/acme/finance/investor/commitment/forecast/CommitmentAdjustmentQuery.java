package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects commitment adjustments. Empty fields match all. */
public record CommitmentAdjustmentQuery(String segment, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(CommitmentAdjustment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CommitmentAdjustment> apply(List<CommitmentAdjustment> items) {
        List<CommitmentAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
