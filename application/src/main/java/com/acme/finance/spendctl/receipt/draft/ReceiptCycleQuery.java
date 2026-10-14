package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects receipt cycles. Empty fields match all. */
public record ReceiptCycleQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(ReceiptCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReceiptCycle> apply(List<ReceiptCycle> items) {
        List<ReceiptCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
