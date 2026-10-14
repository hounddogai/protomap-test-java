package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict receipt exceptions. Empty fields match all. */
public record StrictReceiptExceptionQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(StrictReceiptException item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictReceiptException> apply(List<StrictReceiptException> items) {
        List<StrictReceiptException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
