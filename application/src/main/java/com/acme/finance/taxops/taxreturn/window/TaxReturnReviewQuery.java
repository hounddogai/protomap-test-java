package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return reviews. Empty fields match all. */
public record TaxReturnReviewQuery(String unit, int minLimit, List<String> statuses, int limit) {
    public boolean matches(TaxReturnReview item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnReview> apply(List<TaxReturnReview> items) {
        List<TaxReturnReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
