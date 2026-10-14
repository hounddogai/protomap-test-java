package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary forecast reviews. Empty fields match all. */
public record PrimaryForecastReviewQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PrimaryForecastReview item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryForecastReview> apply(List<PrimaryForecastReview> items) {
        List<PrimaryForecastReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
