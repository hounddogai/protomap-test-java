package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched allocation entries. Empty fields match all. */
public record BatchedAllocationEntryQuery(String locale, double minExposure, List<String> statuses, int limit) {
    public boolean matches(BatchedAllocationEntry item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedAllocationEntry> apply(List<BatchedAllocationEntry> items) {
        List<BatchedAllocationEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
