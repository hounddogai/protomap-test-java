package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal reconciliation checkpoints. Empty fields match all. */
public record SeasonalReconciliationCheckpointQuery(
        String segment,
        int minTenorDays,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalReconciliationCheckpoint item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalReconciliationCheckpoint> apply(List<SeasonalReconciliationCheckpoint> items) {
        List<SeasonalReconciliationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
