package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending cash position requests. Empty fields match all. */
public record PendingCashPositionRequestQuery(String source, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(PendingCashPositionRequest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<PendingCashPositionRequest> apply(List<PendingCashPositionRequest> items) {
        List<PendingCashPositionRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
