package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation ledgers. Empty fields match all. */
public record PerformanceObligationLedgerQuery(String segment, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationLedger item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PerformanceObligationLedger> apply(List<PerformanceObligationLedger> items) {
        List<PerformanceObligationLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
