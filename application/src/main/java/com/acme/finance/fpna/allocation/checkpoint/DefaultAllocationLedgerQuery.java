package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default allocation ledgers. Empty fields match all. */
public record DefaultAllocationLedgerQuery(String country, int minPriority, List<String> statuses, int limit) {
    public boolean matches(DefaultAllocationLedger item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultAllocationLedger> apply(List<DefaultAllocationLedger> items) {
        List<DefaultAllocationLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
