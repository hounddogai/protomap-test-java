package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects accrual checkpoints. Empty fields match all. */
public record AccrualCheckpointQuery(String country, int minRevision, List<String> statuses, int limit) {
    public boolean matches(AccrualCheckpoint item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AccrualCheckpoint> apply(List<AccrualCheckpoint> items) {
        List<AccrualCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
