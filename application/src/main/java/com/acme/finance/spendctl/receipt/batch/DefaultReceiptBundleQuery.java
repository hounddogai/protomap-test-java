package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default receipt bundles. Empty fields match all. */
public record DefaultReceiptBundleQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(DefaultReceiptBundle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultReceiptBundle> apply(List<DefaultReceiptBundle> items) {
        List<DefaultReceiptBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
