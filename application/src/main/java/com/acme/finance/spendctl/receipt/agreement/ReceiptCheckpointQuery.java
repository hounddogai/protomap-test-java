package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects receipt checkpoints. Empty fields match all. */
public record ReceiptCheckpointQuery(String title, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ReceiptCheckpoint item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReceiptCheckpoint> apply(List<ReceiptCheckpoint> items) {
        List<ReceiptCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
