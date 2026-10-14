package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy commitment baselines. Empty fields match all. */
public record LegacyCommitmentBaselineQuery(String name, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(LegacyCommitmentBaseline item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCommitmentBaseline> apply(List<LegacyCommitmentBaseline> items) {
        List<LegacyCommitmentBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
