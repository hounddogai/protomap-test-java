package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback performance obligation claims. Empty fields match all. */
public record FallbackPerformanceObligationClaimQuery(
        String country,
        int minRevision,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackPerformanceObligationClaim item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPerformanceObligationClaim> apply(List<FallbackPerformanceObligationClaim> items) {
        List<FallbackPerformanceObligationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
