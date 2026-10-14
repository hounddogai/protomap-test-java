package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal purchase card checkpoints. Empty fields match all. */
public record SeasonalPurchaseCardCheckpointQuery(String channel, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(SeasonalPurchaseCardCheckpoint item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<SeasonalPurchaseCardCheckpoint> apply(List<SeasonalPurchaseCardCheckpoint> items) {
        List<SeasonalPurchaseCardCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
