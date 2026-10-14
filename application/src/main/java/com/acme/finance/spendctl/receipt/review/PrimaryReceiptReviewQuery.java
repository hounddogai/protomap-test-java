package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary receipt reviews. Empty fields match all. */
public record PrimaryReceiptReviewQuery(String label, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(PrimaryReceiptReview item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryReceiptReview> apply(List<PrimaryReceiptReview> items) {
        List<PrimaryReceiptReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
