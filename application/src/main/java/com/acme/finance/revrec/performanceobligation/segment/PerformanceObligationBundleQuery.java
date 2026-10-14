package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation bundles. Empty fields match all. */
public record PerformanceObligationBundleQuery(String label, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationBundle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationBundle> apply(List<PerformanceObligationBundle> items) {
        List<PerformanceObligationBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
