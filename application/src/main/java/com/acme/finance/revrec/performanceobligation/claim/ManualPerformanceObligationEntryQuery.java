package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual performance obligation entries. Empty fields match all. */
public record ManualPerformanceObligationEntryQuery(String unit, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(ManualPerformanceObligationEntry item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualPerformanceObligationEntry> apply(List<ManualPerformanceObligationEntry> items) {
        List<ManualPerformanceObligationEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
