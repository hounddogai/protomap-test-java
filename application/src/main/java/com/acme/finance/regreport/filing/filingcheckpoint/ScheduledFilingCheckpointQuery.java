package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled filing checkpoints. Empty fields match all. */
public record ScheduledFilingCheckpointQuery(String region, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(ScheduledFilingCheckpoint item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<ScheduledFilingCheckpoint> apply(List<ScheduledFilingCheckpoint> items) {
        List<ScheduledFilingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
