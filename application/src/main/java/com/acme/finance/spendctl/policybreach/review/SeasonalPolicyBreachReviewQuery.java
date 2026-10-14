package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal policy breach reviews. Empty fields match all. */
public record SeasonalPolicyBreachReviewQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(SeasonalPolicyBreachReview item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<SeasonalPolicyBreachReview> apply(List<SeasonalPolicyBreachReview> items) {
        List<SeasonalPolicyBreachReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
