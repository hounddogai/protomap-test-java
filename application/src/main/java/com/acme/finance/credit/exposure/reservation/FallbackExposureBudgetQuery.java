package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback exposure budgets. Empty fields match all. */
public record FallbackExposureBudgetQuery(String segment, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(FallbackExposureBudget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackExposureBudget> apply(List<FallbackExposureBudget> items) {
        List<FallbackExposureBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
