package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive elimination checkpoints. Empty fields match all. */
public record AdaptiveEliminationCheckpointQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveEliminationCheckpoint item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveEliminationCheckpoint> apply(List<AdaptiveEliminationCheckpoint> items) {
        List<AdaptiveEliminationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
