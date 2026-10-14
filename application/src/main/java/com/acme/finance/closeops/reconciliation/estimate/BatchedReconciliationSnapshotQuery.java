package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched reconciliation snapshots. Empty fields match all. */
public record BatchedReconciliationSnapshotQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(BatchedReconciliationSnapshot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedReconciliationSnapshot> apply(List<BatchedReconciliationSnapshot> items) {
        List<BatchedReconciliationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
