package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient performance obligation ledgers. Empty fields match all. */
public record LenientPerformanceObligationLedgerQuery(
        String source,
        double minScore,
        List<String> statuses,
        int limit) {
    public boolean matches(LenientPerformanceObligationLedger item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<LenientPerformanceObligationLedger> apply(List<LenientPerformanceObligationLedger> items) {
        List<LenientPerformanceObligationLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
