package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted rating batches. Empty fields match all. */
public record WeightedRatingBatchQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(WeightedRatingBatch item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedRatingBatch> apply(List<WeightedRatingBatch> items) {
        List<WeightedRatingBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
