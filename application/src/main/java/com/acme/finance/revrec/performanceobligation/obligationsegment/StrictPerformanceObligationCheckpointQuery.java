package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict performance obligation checkpoints. Empty fields match all. */
public record StrictPerformanceObligationCheckpointQuery(
        String title,
        double minCeiling,
        List<String> statuses,
        int limit) {
    public boolean matches(StrictPerformanceObligationCheckpoint item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPerformanceObligationCheckpoint> apply(List<StrictPerformanceObligationCheckpoint> items) {
        List<StrictPerformanceObligationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
