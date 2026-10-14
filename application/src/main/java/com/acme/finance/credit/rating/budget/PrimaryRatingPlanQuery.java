package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary rating plans. Empty fields match all. */
public record PrimaryRatingPlanQuery(String category, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PrimaryRatingPlan item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryRatingPlan> apply(List<PrimaryRatingPlan> items) {
        List<PrimaryRatingPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
