package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled purchase card checkpoints. Empty fields match all. */
public record ScheduledPurchaseCardCheckpointQuery(String category, double minCost, List<String> statuses, int limit) {
    public boolean matches(ScheduledPurchaseCardCheckpoint item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledPurchaseCardCheckpoint> apply(List<ScheduledPurchaseCardCheckpoint> items) {
        List<ScheduledPurchaseCardCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
