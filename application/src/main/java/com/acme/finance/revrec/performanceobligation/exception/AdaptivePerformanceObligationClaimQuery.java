package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive performance obligation claims. Empty fields match all. */
public record AdaptivePerformanceObligationClaimQuery(
        String region,
        int minTenorDays,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptivePerformanceObligationClaim item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptivePerformanceObligationClaim> apply(List<AdaptivePerformanceObligationClaim> items) {
        List<AdaptivePerformanceObligationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
