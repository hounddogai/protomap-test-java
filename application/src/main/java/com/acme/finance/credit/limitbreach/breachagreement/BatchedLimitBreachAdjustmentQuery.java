package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched limit breach adjustments. Empty fields match all. */
public record BatchedLimitBreachAdjustmentQuery(String title, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(BatchedLimitBreachAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedLimitBreachAdjustment> apply(List<BatchedLimitBreachAdjustment> items) {
        List<BatchedLimitBreachAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
