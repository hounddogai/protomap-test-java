package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default spend limit reviews. Empty fields match all. */
public record DefaultSpendLimitReviewQuery(String segment, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(DefaultSpendLimitReview item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultSpendLimitReview> apply(List<DefaultSpendLimitReview> items) {
        List<DefaultSpendLimitReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
