package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual purchase card checkpoints. Empty fields match all. */
public record ManualPurchaseCardCheckpointQuery(
        String title,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(ManualPurchaseCardCheckpoint item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualPurchaseCardCheckpoint> apply(List<ManualPurchaseCardCheckpoint> items) {
        List<ManualPurchaseCardCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
