package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback performance obligation entries. Empty fields match all. */
public record FallbackPerformanceObligationEntryQuery(
        String region,
        int minAttempts,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackPerformanceObligationEntry item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPerformanceObligationEntry> apply(List<FallbackPerformanceObligationEntry> items) {
        List<FallbackPerformanceObligationEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
