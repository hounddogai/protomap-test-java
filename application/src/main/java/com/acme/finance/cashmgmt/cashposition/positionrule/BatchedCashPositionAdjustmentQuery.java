package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched cash position adjustments. Empty fields match all. */
public record BatchedCashPositionAdjustmentQuery(String source, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(BatchedCashPositionAdjustment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<BatchedCashPositionAdjustment> apply(List<BatchedCashPositionAdjustment> items) {
        List<BatchedCashPositionAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
