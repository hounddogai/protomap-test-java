package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling spend limit reviews. Empty fields match all. */
public record RollingSpendLimitReviewQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(RollingSpendLimitReview item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingSpendLimitReview> apply(List<RollingSpendLimitReview> items) {
        List<RollingSpendLimitReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
