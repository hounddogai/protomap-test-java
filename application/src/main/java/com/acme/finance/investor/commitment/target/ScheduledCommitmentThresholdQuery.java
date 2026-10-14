package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled commitment thresholds. Empty fields match all. */
public record ScheduledCommitmentThresholdQuery(String label, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(ScheduledCommitmentThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCommitmentThreshold> apply(List<ScheduledCommitmentThreshold> items) {
        List<ScheduledCommitmentThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
