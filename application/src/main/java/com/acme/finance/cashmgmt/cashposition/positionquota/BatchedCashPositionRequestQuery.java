package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched cash position requests. Empty fields match all. */
public record BatchedCashPositionRequestQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(BatchedCashPositionRequest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedCashPositionRequest> apply(List<BatchedCashPositionRequest> items) {
        List<BatchedCashPositionRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
