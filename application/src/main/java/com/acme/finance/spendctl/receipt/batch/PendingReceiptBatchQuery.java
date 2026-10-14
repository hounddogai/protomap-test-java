package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending receipt batches. Empty fields match all. */
public record PendingReceiptBatchQuery(String name, int minLimit, List<String> statuses, int limit) {
    public boolean matches(PendingReceiptBatch item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingReceiptBatch> apply(List<PendingReceiptBatch> items) {
        List<PendingReceiptBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
