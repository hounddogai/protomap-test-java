package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default forecast reviews. Empty fields match all. */
public record DefaultForecastReviewQuery(String source, int minRetries, List<String> statuses, int limit) {
    public boolean matches(DefaultForecastReview item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultForecastReview> apply(List<DefaultForecastReview> items) {
        List<DefaultForecastReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
