package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation checkpoints. Empty fields match all. */
public record PerformanceObligationCheckpointQuery(String source, int minPriority, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationCheckpoint item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationCheckpoint> apply(List<PerformanceObligationCheckpoint> items) {
        List<PerformanceObligationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
