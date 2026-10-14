package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered performance obligation reviews. Empty fields match all. */
public record TieredPerformanceObligationReviewQuery(
        String title,
        int minBookingDate,
        List<String> statuses,
        int limit) {
    public boolean matches(TieredPerformanceObligationReview item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredPerformanceObligationReview> apply(List<TieredPerformanceObligationReview> items) {
        List<TieredPerformanceObligationReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
