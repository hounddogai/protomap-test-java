package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects commitment baselines. Empty fields match all. */
public record CommitmentBaselineQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(CommitmentBaseline item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CommitmentBaseline> apply(List<CommitmentBaseline> items) {
        List<CommitmentBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
