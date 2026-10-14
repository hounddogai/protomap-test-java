package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched capital call reviews. Empty fields match all. */
public record BatchedCapitalCallReviewQuery(String category, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(BatchedCapitalCallReview item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedCapitalCallReview> apply(List<BatchedCapitalCallReview> items) {
        List<BatchedCapitalCallReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
