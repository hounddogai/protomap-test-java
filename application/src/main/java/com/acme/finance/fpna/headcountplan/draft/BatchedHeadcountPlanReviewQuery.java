package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched headcount plan reviews. Empty fields match all. */
public record BatchedHeadcountPlanReviewQuery(String title, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(BatchedHeadcountPlanReview item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedHeadcountPlanReview> apply(List<BatchedHeadcountPlanReview> items) {
        List<BatchedHeadcountPlanReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
