package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation claims. Empty fields match all. */
public record PerformanceObligationClaimQuery(String source, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationClaim item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationClaim> apply(List<PerformanceObligationClaim> items) {
        List<PerformanceObligationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
