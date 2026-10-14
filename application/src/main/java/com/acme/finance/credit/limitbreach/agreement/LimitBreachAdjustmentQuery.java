package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach adjustments. Empty fields match all. */
public record LimitBreachAdjustmentQuery(String category, double minScore, List<String> statuses, int limit) {
    public boolean matches(LimitBreachAdjustment item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<LimitBreachAdjustment> apply(List<LimitBreachAdjustment> items) {
        List<LimitBreachAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
