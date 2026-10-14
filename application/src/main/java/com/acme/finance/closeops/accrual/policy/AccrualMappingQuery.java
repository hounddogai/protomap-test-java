package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects accrual mappings. Empty fields match all. */
public record AccrualMappingQuery(String label, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(AccrualMapping item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AccrualMapping> apply(List<AccrualMapping> items) {
        List<AccrualMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
