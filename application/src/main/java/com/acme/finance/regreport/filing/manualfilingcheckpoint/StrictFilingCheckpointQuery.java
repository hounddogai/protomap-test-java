package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict filing checkpoints. Empty fields match all. */
public record StrictFilingCheckpointQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(StrictFilingCheckpoint item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictFilingCheckpoint> apply(List<StrictFilingCheckpoint> items) {
        List<StrictFilingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
