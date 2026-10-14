package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation profiles. Empty fields match all. */
public record PerformanceObligationProfileQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationProfile> apply(List<PerformanceObligationProfile> items) {
        List<PerformanceObligationProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
