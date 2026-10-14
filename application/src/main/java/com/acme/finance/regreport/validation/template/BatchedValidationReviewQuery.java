package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched validation reviews. Empty fields match all. */
public record BatchedValidationReviewQuery(String segment, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(BatchedValidationReview item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedValidationReview> apply(List<BatchedValidationReview> items) {
        List<BatchedValidationReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
