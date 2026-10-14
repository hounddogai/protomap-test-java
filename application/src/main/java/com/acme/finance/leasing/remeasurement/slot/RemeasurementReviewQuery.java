package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement reviews. Empty fields match all. */
public record RemeasurementReviewQuery(String unit, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(RemeasurementReview item) {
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

    public List<RemeasurementReview> apply(List<RemeasurementReview> items) {
        List<RemeasurementReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
