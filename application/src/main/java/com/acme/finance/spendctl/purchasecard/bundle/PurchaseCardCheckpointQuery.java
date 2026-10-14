package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card checkpoints. Empty fields match all. */
public record PurchaseCardCheckpointQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardCheckpoint item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardCheckpoint> apply(List<PurchaseCardCheckpoint> items) {
        List<PurchaseCardCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
