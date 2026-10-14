package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted commitment baselines. Empty fields match all. */
public record WeightedCommitmentBaselineQuery(String name, int minSequence, List<String> statuses, int limit) {
    public boolean matches(WeightedCommitmentBaseline item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<WeightedCommitmentBaseline> apply(List<WeightedCommitmentBaseline> items) {
        List<WeightedCommitmentBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
