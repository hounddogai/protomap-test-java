package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled elimination estimates. Empty fields match all. */
public record ScheduledEliminationEstimateQuery(String channel, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(ScheduledEliminationEstimate item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledEliminationEstimate> apply(List<ScheduledEliminationEstimate> items) {
        List<ScheduledEliminationEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
