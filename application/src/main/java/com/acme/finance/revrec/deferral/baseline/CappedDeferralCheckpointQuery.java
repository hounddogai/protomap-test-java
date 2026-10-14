package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped deferral checkpoints. Empty fields match all. */
public record CappedDeferralCheckpointQuery(String region, double minBudget, List<String> statuses, int limit) {
    public boolean matches(CappedDeferralCheckpoint item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<CappedDeferralCheckpoint> apply(List<CappedDeferralCheckpoint> items) {
        List<CappedDeferralCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
