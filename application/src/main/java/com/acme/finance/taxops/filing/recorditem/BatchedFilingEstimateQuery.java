package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched filing estimates. Empty fields match all. */
public record BatchedFilingEstimateQuery(String locale, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(BatchedFilingEstimate item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<BatchedFilingEstimate> apply(List<BatchedFilingEstimate> items) {
        List<BatchedFilingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
