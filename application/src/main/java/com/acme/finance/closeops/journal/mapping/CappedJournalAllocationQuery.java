package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped journal allocations. Empty fields match all. */
public record CappedJournalAllocationQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(CappedJournalAllocation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedJournalAllocation> apply(List<CappedJournalAllocation> items) {
        List<CappedJournalAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
