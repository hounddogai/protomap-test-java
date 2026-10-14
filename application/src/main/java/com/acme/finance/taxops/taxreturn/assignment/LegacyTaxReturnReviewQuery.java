package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy tax return reviews. Empty fields match all. */
public record LegacyTaxReturnReviewQuery(String label, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(LegacyTaxReturnReview item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LegacyTaxReturnReview> apply(List<LegacyTaxReturnReview> items) {
        List<LegacyTaxReturnReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
