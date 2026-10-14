package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled commitment metrics. Empty fields match all. */
public record ScheduledCommitmentMetricQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ScheduledCommitmentMetric item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCommitmentMetric> apply(List<ScheduledCommitmentMetric> items) {
        List<ScheduledCommitmentMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
