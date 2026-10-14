package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped tax return batches. Empty fields match all. */
public record CappedTaxReturnBatchQuery(String locale, double minAmount, List<String> statuses, int limit) {
    public boolean matches(CappedTaxReturnBatch item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedTaxReturnBatch> apply(List<CappedTaxReturnBatch> items) {
        List<CappedTaxReturnBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
